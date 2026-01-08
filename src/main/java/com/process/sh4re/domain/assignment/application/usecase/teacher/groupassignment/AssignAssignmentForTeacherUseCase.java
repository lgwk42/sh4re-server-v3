package com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.AssignAssignmentData;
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
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class AssignAssignmentForTeacherUseCase {
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final GroupRepository groupRepository;
    private final AssignmentRepository assignmentRepository;
    private final CheckTeacherPolicy checkTeacherPolicy;
    private final UserRepository userRepository;

    // 과제 할당
    public void assignAssignment(AssignAssignmentData.Command command) {
        checkTeacherPolicy.check(command.actor());

        User user = userRepository.findById(command.actor().userId())
                .orElseThrow(UserNotFoundException::new);

        Group group = groupRepository.findById(command.groupId())
                .orElseThrow(GroupNotFoundException::new);

        Assignment assignment = assignmentRepository.findById(command.assignmentId())
                .orElseThrow(AssignmentNotFoundException::new);

        GroupAssignment groupAssignment = GroupAssignment.builder()
                .deadline(command.deadline())
                .status(GroupAssignmentStatus.ALLOCATED)
                .user(user)
                .group(group)
                .assignment(assignment)
                .build();

        groupAssignmentRepository.save(groupAssignment);
    }
}
