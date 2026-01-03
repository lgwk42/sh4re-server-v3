package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.read.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentsShallowData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.exception.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AssignmentForStudentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final CheckStudentPolicy checkStudentPolicy;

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
        checkStudentPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        return FindAssignmentDetailedData.Result.builder()
                .id(assignment.getId())
                .subjectId(assignment.getSubject().getId())
                .unitId(assignment.getUnit().getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .attachedFiles()
                .testCases()
                .mySubmission()
                .deadline(assignment.getDeadline())
                .status(assignment.getStatus())
                .build();
    }
}
