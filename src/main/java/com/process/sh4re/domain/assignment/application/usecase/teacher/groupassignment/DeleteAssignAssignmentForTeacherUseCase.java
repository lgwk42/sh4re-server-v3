package com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.DeleteAssignmentData;
import com.process.sh4re.domain.assignment.policy.ModifyGroupAssignmentPolicy;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class DeleteAssignAssignmentForTeacherUseCase {
    private final ModifyGroupAssignmentPolicy modifyGroupAssignmentPolicy;
    private final GroupAssignmentRepository groupAssignmentRepository;

    // 과제 할당 취소
    public void execute(DeleteAssignmentData.Command command) {
        modifyGroupAssignmentPolicy.check(command.actor(), command.id());

        groupAssignmentRepository.deleteById(command.id());
    }
}
