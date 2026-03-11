package com.process.sh4re.domain.assignment.application.usecase.student;

import com.process.sh4re.domain.assignment.application.data.student.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.mapper.student.FindAssignmentDetailedDataMapper;
import com.process.sh4re.domain.assignment.application.mapper.student.FindUnitAssignmentsDataMapper;
import com.process.sh4re.domain.assignment.application.mapper.vo.UnitAssignmentsVoMapper;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.notfound.GroupAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.vo.UnitAssignmentVo;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.domain.entity.UserGroup;
import com.process.sh4re.domain.group.exception.notfound.GroupNotFoundException;
import com.process.sh4re.domain.group.exception.notfound.UserGroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import com.process.sh4re.domain.group.repository.UserGroupRepository;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FindAssignmentForStudentUseCase {
    private final CheckStudentPolicy checkStudentPolicy;
    private final GroupRepository groupRepository;
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final UserGroupRepository userGroupRepository;
    private final TestCaseRepository testCaseRepository;

    // 단원별 과제 전체 조회
    public FindUnitAssignmentsData.Result execute(FindUnitAssignmentsData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        Group group = groupRepository.findById(command.id())
                .orElseThrow(GroupNotFoundException::new);

        List<GroupAssignment> groupAssignments = groupAssignmentRepository
                .findAllByGroup_IdAndGroup_Subject_Id(command.id(), group.getSubject().getId());

        List<UnitAssignmentVo> unitAssignmentsVo = UnitAssignmentsVoMapper.toVoList(groupAssignments);

        return FindUnitAssignmentsDataMapper.toResult(unitAssignmentsVo);
    }

    // 과제 상세 정보 검색
    public FindAssignmentDetailedData.Result execute(FindAssignmentDetailedData.Command command) {
        // 학생 권한 체크
        checkStudentPolicy.check(command.actor());

        GroupAssignment groupAssignment = groupAssignmentRepository.findById(command.id())
                .orElseThrow(GroupAssignmentNotFoundException::new);

        UserGroup userGroup = userGroupRepository.findByGroupIdAndUserId(groupAssignment.getGroup().getId(), command.actor().userId())
                .orElseThrow(UserGroupNotFoundException::new);

        // 예외처리 패스
        Submission submission = submissionRepository
                .findByUserInfo_User_IdAndGroupAssignment_Id(command.actor().userId(), userGroup.getId())
                .get();

        List<TestCase> testCases = testCaseRepository
                .findAllByAssignment_Id(groupAssignment.getAssignment().getId());

        return FindAssignmentDetailedDataMapper.toResult(groupAssignment, submission, testCases);
    }
}
