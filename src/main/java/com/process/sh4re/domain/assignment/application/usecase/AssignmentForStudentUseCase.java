package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.student.read.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.read.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.exception.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.MySubmissionRepository;
import com.process.sh4re.domain.assignment.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AssignmentForStudentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final CheckStudentPolicy checkStudentPolicy;
    private final MySubmissionRepository mySubmissionRepository;

    // 단원별 과제 전체 조회
    public FindUnitAssignmentsData.Result findUnitAssignments(FindUnitAssignmentsData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        // subjectId 기준 전체 과제 조회
        List<Assignment> assignments = assignmentRepository.findAllBySubject_id(command.id());

        // Assignment -> FindAssignmentShallowData.Result 변환
        List<FindAssignmentShallowData.Result> shallowList = assignments.stream()
                .map(a -> FindAssignmentShallowData.Result.builder()
                        .id(a.getId())
                        .subjectId(a.getSubject().getId())
                        .unitId(a.getUnit().getId()) // 단원 ID
                        .title(a.getTitle())
                        .description(a.getDescription())
                        .deadline(a.getDeadline())
                        .status(a.getStatus())
                        .build()
                )
                .collect(Collectors.toList());

        // 단원(Unit)별로 과제 묶기
        Map<Long, List<FindAssignmentShallowData.Result>> unitMap = shallowList.stream()
                .collect(Collectors.groupingBy(FindAssignmentShallowData.Result::unitId));

        // 단원별 DTO 변환
        List<FindUnitAssignmentsData.UnitAssignment> unitAssignments = unitMap.entrySet().stream()
                .map(entry -> {
                    Long unitId = entry.getKey();
                    List<FindAssignmentShallowData.Result> unitAssignmentList = entry.getValue();

                    // 첫 번째 과제에서 단원 이름과 orderIndex 가져오기
                    Assignment firstAssignment = assignments.stream()
                            .filter(a -> a.getUnit().getId().equals(unitId))
                            .findFirst()
                            .orElseThrow();

                    String unitName = firstAssignment.getUnit().getTitle();
                    Integer orderIndex = firstAssignment.getUnit().getOrderIndex();

                    // FindAssignmentsShallowData.Result 생성
                    FindAssignmentsShallowData.Result assignmentsResult = FindAssignmentsShallowData.Result.builder()
                            .assignments(unitAssignmentList)
                            .build();

                    // 단원 DTO 생성
                    return FindUnitAssignmentsData.UnitAssignment.builder()
                            .unitId(unitId)
                            .unitName(unitName)
                            .orderIndex(orderIndex)
                            .assignments(assignmentsResult)
                            .build();
                })
                .collect(Collectors.toList());

        // 최종 Result 반환
        return FindUnitAssignmentsData.Result.builder()
                .unitAssignments(unitAssignments)
                .build();
    }

    // 과제 상세 정보 검색
    public FindAssignmentDetailedData.Result findAssignmentDetailed(FindAssignmentDetailedData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        // 과제 조회
        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        // 첨부 파일 VO 변환
        AttachedFilesVo.Response attachedFiles = AttachedFilesVo.Response.builder()
                .attachedFiles(
                        assignment.getAttachedFiles().stream()
                                .map(f -> AttachedFilesVo.AttachedFile.builder()
                                        .id(f.getId())
                                        .title(f.getFileName())
                                        .url(f.getFileContent()) // URL 혹은 실제 경로
                                        .build())
                                .toList()
                )
                .build();

        // 테스트케이스 VO 변환
        TestCasesVo.Response testCases = TestCasesVo.Response.builder()
                .testCases(
                        assignment.getTestCases().stream()
                                .map(tc -> TestCasesVo.TestCase.builder()
                                        .id(tc.getId())
                                        .input(tc.getInput())
                                        .output(tc.getOutput())
                                        .isPublic(tc.getIsPublic())
                                        .build())
                                .toList()
                )
                .build();

        // 내 제출 정보 조회
        MySubmission submission = mySubmissionRepository.findByAssignmentIdAndActorId(
                        assignment.getId(), command.actor().userId())
                .orElse(null);

        // MySubmission VO 생성
        MySubmissionVo mySubmission = null;

        if (submission != null) {
            // 코드 파일 VO
            // 폴더 내 파일은 재귀적으로 처리, 최상위 파일 목록은 없다고 가정
            FilesVo.Response filesVo = FilesVo.Response.builder()
                    .files(submission.getFolders().stream()
                            .flatMap(folder -> folder.getFiles().stream()
                                    .map(f -> FilesVo.File.builder()
                                            .fileName(f.getFileName())
                                            .fileContent(f.getFileContent())
                                            .build())
                            )
                            .toList()
                    )
                    .build();

            // 폴더 VO 재귀 처리
            FoldersVo.Response foldersVo = mapFolders(submission.getFolders());

            // 코드 조각 VO
            CodePiecesVo.Response codePieces = CodePiecesVo.Response.builder()
                    .codePieces(submission.getCodePieces().stream()
                            .map(cp -> CodePiecesVo.CodePiece.builder()
                                    .title(cp.getTitle())
                                    .content(cp.getContent())
                                    .language(cp.getLanguage())
                                    .build())
                            .toList())
                    .build();

            // CodePile VO
            CodePileVo codePile = CodePileVo.builder()
                    .files(filesVo)
                    .folders(foldersVo)
                    .build();

            // 첨부 파일 VO (MySubmission 첨부파일)
            AttachedFilesVo.Response attachedFilesVo = AttachedFilesVo.Response.builder()
                    .attachedFiles(submission.getAttachedFiles().stream()
                            .map(f -> AttachedFilesVo.AttachedFile.builder()
                                    .id(f.getId())
                                    .title(f.getFileName())
                                    .url(f.getFileContent())
                                    .build())
                            .toList())
                    .build();

            // MySubmission VO 최종
            mySubmission = MySubmissionVo.builder()
                    .codePile(codePile)
                    .codePieces(codePieces)
                    .attachedFiles(attachedFilesVo)
                    .build();
        }ㅇ

        // 최종 Result 반환
        return FindAssignmentDetailedData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getSubject().getId())
                .unitId(assignment.getUnit().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .attachedFiles(attachedFiles)
                .testCases(testCases)
                .mySubmission(mySubmission)
                .deadline(assignment.getDeadline())
                .status(assignment.getStatus())
                .build();
    }

    private FoldersVo.Response mapFolders(List<Folder> folders) {
        return FoldersVo.Response.builder()
                .folders(folders.stream()
                        .map(f -> FoldersVo.Folder.builder()
                                .folderName(f.getFolderName())
                                .files(FilesVo.Response.builder()
                                        .files(f.getFiles().stream()
                                                .map(file -> FilesVo.File.builder()
                                                        .fileName(file.getFileName())
                                                        .fileContent(file.getFileContent())
                                                        .build())
                                                .toList())
                                        .build())
                                .folders(mapFolders(f.getSubFolders()))
                                .build())
                        .toList())
                .build();
    }
}
