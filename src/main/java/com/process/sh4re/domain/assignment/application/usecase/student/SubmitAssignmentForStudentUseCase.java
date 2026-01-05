package com.process.sh4re.domain.assignment.application.usecase.student;

import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.domain.entity.*;
import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.exception.notfound.ClassAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.ClassAssignmentRepository;
import com.process.sh4re.domain.assignment.repository.UserAssignmentRepository;
import com.process.sh4re.domain.auth.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.common.policy.CheckStudentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.user.application.data.GetCurrentClassPlacementData;
import com.process.sh4re.domain.user.application.usecase.GetCurrentClassPlacementUseCase;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.ClassPlacementNotFoundException;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SubmitAssignmentForStudentUseCase {
    private final CheckStudentPolicy checkStudentPolicy;
    private final AssignmentRepository assignmentRepository;
    private final UserAssignmentRepository userAssignmentRepository;
    private final UserRepository userRepository;
    private final ClassAssignmentRepository classAssignmentRepository;
    private final ClassPlacementRepository classPlacementRepository;
    private final GetCurrentClassPlacementUseCase getCurrentClassPlacementUseCase;

    // 과제 제출
    public SubmitAssignmentsData.Result execute(SubmitAssignmentsData.Command command) {
        checkStudentPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        User user = userRepository.findById(command.actor().userId())
                .orElseThrow(UserNotFoundException::new);

        ClassPlacement classPlacement = getCurrentClassPlacementUseCase.execute(
            new GetCurrentClassPlacementData.Command(command.actor())
        ).classPlacement();

        ClassAssignment classAssignment = classAssignmentRepository
                .findByClassPlacement_IdAndAssignment_Id(classPlacement.getId(), assignment.getId())
                .orElseThrow(ClassAssignmentNotFoundException::new);

        UserAssignment userAssignment = UserAssignment.builder()
                .user(user)
                .classAssignment(classAssignment)
                .status(AssignmentStatus.SUBMITTED)
                .codePile(command.codePile())
                .codePieces(command.codePieces())
                .attachedFiles(command.attachedFiles())
                .build();

        userAssignmentRepository.save(userAssignment);

        return SubmitAssignmentsData.Result.builder()
                .id(userAssignment.getClassAssignment().getAssignment().getId())
                .build();
    }
}
