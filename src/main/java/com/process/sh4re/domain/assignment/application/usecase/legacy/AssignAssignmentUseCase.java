package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.AssignAssignmentData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.domain.enums.GroupAssignmentStatus;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.exception.notfound.GroupNotFoundException;
import com.process.sh4re.domain.group.repository.GroupRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class AssignAssignmentUseCase {
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final GroupRepository groupRepository;
    private final AssignmentRepository assignmentRepository;
    private final CheckTeacherPolicy checkTeacherPolicy;

    // 과제 할당
    public void assignAssignment(AssignAssignmentData.Command command) {
        checkTeacherPolicy.check(command.actor());

        Group group = groupRepository.findById(command.groupId())
                .orElseThrow(GroupNotFoundException::new);

        Assignment assignment = assignmentRepository.findById(command.assignmentId())
                .orElseThrow(AssignmentNotFoundException::new);

        GroupAssignment groupAssignment = GroupAssignment.builder()
                .deadline(command.deadline())
                .status(GroupAssignmentStatus.ALLOCATED)
                .group(group)
                .assignment(assignment)
                .build();

        groupAssignmentRepository.save(groupAssignment);
    }
}
