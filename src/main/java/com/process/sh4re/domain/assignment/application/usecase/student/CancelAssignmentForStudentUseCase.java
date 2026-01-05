package com.process.sh4re.domain.assignment.application.usecase.student;

import com.process.sh4re.domain.assignment.application.data.student.cancel.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.UserAssignment;
import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.exception.notfound.UserAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.UserAssignmentRepository;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CancelAssignmentForStudentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final CheckStudentPolicy checkStudentPolicy;
    private final UserRepository userRepository;
    private final UserAssignmentRepository userAssignmentRepository;

    // 제출 취소
    public CancelAssignmentsData.Result execute(CancelAssignmentsData.Command command) {
        checkStudentPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        User user = userRepository.findById(command.actor().userId())
                .orElseThrow(UserNotFoundException::new);

        UserAssignment userAssignment = userAssignmentRepository
                .findByAssignmentIdAndUserId(assignment.getId(), user.getId())
                .orElseThrow(UserAssignmentNotFoundException::new);

        userAssignment.setStatus(AssignmentStatus.PENDING);

        return CancelAssignmentsData.Result.builder()
                .id(userAssignment.getClassAssignment().getAssignment().getId())
                .build();
    }
}
