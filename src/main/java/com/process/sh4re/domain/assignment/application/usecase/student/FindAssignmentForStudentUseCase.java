package com.process.sh4re.domain.assignment.application.usecase.student;

import com.process.sh4re.domain.assignment.application.data.student.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.legacy.FindAssignmentShallowData;
import com.process.sh4re.domain.assignment.application.mapper.student.find.*;
import com.process.sh4re.domain.assignment.application.mapper.vo.*;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.vo.*;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FindAssignmentForStudentUseCase {
    private final CheckStudentPolicy checkStudentPolicy;
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final TestCaseRepository testCaseRepository;

    // 단원별 과제 전체 조회
    public FindUnitAssignmentsData.Result execute(FindUnitAssignmentsData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        Group group = groupRepository.findById(command.id())
                .orElseThrow();

        List<GroupAssignment> groupAssignments = groupAssignmentRepository
                .findAllByGroup_IdAndGroup_Subject_Id(command.id(), );

        // UserAssignment -> FindAssignmentShallowData.Result 변환
        List<FindAssignmentShallowData.Result> shallowList = FindAssignmentShallowDataMapper.toResultList(userAssignments);

        // 단원(Unit)별로 과제 묶기
        Map<Long, List<FindAssignmentShallowData.Result>> unitMap = shallowList.stream()
                .collect(Collectors.groupingBy(FindAssignmentShallowData.Result::unitId));

        // 단원별 DTO 변환
        List<FindUnitAssignmentsData.UnitAssignment> unitAssignments =
                FindUnitAssignmentsDataMapper.toUnitAssignments(unitMap, userAssignments);

        // 최종 Result 반환
        return FindUnitAssignmentsData.Result.builder()
                .unitAssignments(unitAssignments)
                .build();
    }

    // 과제 상세 정보 검색
    public FindAssignmentDetailedData.Result execute(FindAssignmentDetailedData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        // UserAssignment 조회 (JOIN FETCH로 필요한 모든 데이터 가져오기)
        UserAssignment userAssignment = userAssignmentRepository.findByAssignmentIdAndUserId(command.id(), command.actor().userId())
                .orElseThrow(UserAssignmentNotFoundException::new);

        // Assignment 가져오기
        Assignment assignment = userAssignment.getClassAssignment().getAssignment();

        // 테스트케이스 VO 변환
        List<TestCase> testCases = testCaseRepository.findAllByAssignment_Id(command.id());
        TestCasesVo.Vo testCasesVo = TestCasesVoMapper.toVo(testCases);

        // 내 제출 정보는 UserAssignment에 이미 있음
        MySubmissionVo mySubmissionVo = MySubmissionVoMapper.toVo(userAssignment);

        AttachedFilesVo.Vo attachedFiles = assignment.getAttachedFiles();

        // 작성자 정보
        User author = userRepository.findById(assignment.getUser().getId())
                .orElseThrow(UserNotFoundException::new);

        // 최종 Result 반환
        return FindAssignmentDetailedDataMapper.toResult(
                assignment,
                testCasesVo,
                mySubmissionVo,
                author.getName(),
                attachedFiles
        );
    }
}
