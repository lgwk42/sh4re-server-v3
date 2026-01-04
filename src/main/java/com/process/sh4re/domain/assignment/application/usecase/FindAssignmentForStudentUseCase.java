package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.mapper.student.find.*;
import com.process.sh4re.domain.assignment.application.mapper.vo.*;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.ClassAssignment;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.ClassAssignmentRepository;
import com.process.sh4re.domain.assignment.repository.UserAssignmentRepository;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.vo.*;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FindAssignmentForStudentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final CheckStudentPolicy checkStudentPolicy;
    private final ClassAssignmentRepository classAssignmentRepository;
    private final UserAssignmentRepository userAssignmentRepository;
    private final ClassPlacementRepository classPlacementRepository;
    private final UserRepository userRepository;

    // 단원별 과제 전체 조회
    public FindUnitAssignmentsData.Result execute(FindUnitAssignmentsData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());
        //TODO: 수강중인 학생인지 확인

        // subjectId 기준 할당된 전체 과제 조회
        List<Assignment> assignments = assignmentRepository.findAllBySubject_id(command.id());
        //TODO: 할당되었는지 확인

        ClassPlacement classPlacement = classPlacementRepository.findByUserId(command.id())
                .orElseThrow(ClassPlacement);

        ClassAssignment classAssignment = classAssignmentRepository.findById()

        // Assignment -> FindAssignmentShallowData.Result 변환
        List<FindAssignmentShallowData.Result> shallowList = assignments.stream()
                .map(FindAssignmentShallowDataMapper::toShallow)
                .collect(Collectors.toList());


        // 단원(Unit)별로 과제 묶기
        Map<Long, List<FindAssignmentShallowData.Result>> unitMap = shallowList.stream()
                .collect(Collectors.groupingBy(FindAssignmentShallowData.Result::unitId));

        // 단원별 DTO 변환
        List<FindUnitAssignmentsData.UnitAssignment> unitAssignments =
                FindUnitAssignmentsDataMapper.toUnitAssignments(unitMap, assignments);

        // 최종 Result 반환
        return FindUnitAssignmentsData.Result.builder()
                .unitAssignments(unitAssignments)
                .build();
    }

    // 과제 상세 정보 검색
    public FindAssignmentDetailedData.Result execute(FindAssignmentDetailedData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());
        //TODO: 수강중인 학생인지 확인

        // 과제 조회
        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);
        //TODO: 할당되었는지 확인

        // 테스트케이스 VO 변환
        TestCasesVo.Vo testCasesVo = TestCasesVoMapper.toVo(assignment.getTestCases());

        // 내 제출 정보 조회
        MySubmission mySubmission = mySubmissionRepository.findByAssignmentIdAndActorId(
                        assignment.getId(), command.actor().userId())
                .orElse(null);

        MySubmissionVo mySubmissionVo = MySubmissionVoMapper.toVo(mySubmission);

        User user = userRepository.findById(command.id())
                .orElseThrow(UserNotFoundException::new);

        AttachedFilesVo.Vo attachedFiles = AttachedFilesVoMapper.toVo(assignment.getAttachedFiles());

        // 최종 Result 반환
        return FindAssignmentDetailedDataMapper.toResult(
                assignment,
                testCasesVo,
                mySubmissionVo,
                user.getName(),
                attachedFiles
        );
    }
}
