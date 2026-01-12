package com.process.sh4re.domain.assignment.application.usecase.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.DeleteAssignmentData;
import com.process.sh4re.domain.assignment.policy.ModifyAssignmentPolicy;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class DeleteAssignmentForTeacherUseCase {
    private final AssignmentRepository assignmentRepository;
    private final ModifyAssignmentPolicy modifyAssignmentPolicy;

    // 과제 삭제
    public void execute(DeleteAssignmentData.Command command) {
        modifyAssignmentPolicy.check(command.actor(), command.id());

        assignmentRepository.deleteById(command.id());
    }
}
