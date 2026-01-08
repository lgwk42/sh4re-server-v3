package com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.ExpireAssignmentData;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.domain.enums.GroupAssignmentStatus;
import com.process.sh4re.domain.assignment.exception.notfound.GroupAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.policy.ModifyGroupAssignmentPolicy;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class ExpireAssignAssignmentForTeacherUseCase {
    private final ModifyGroupAssignmentPolicy modifyGroupAssignmentPolicy;
    private final GroupAssignmentRepository groupAssignmentRepository;

    // 과제 할당 취소
    public void execute(ExpireAssignmentData.Command command) {
        modifyGroupAssignmentPolicy.check(command.actor(), command.id());

        GroupAssignment groupAssignment = groupAssignmentRepository.findById(command.id())
                .orElseThrow(GroupAssignmentNotFoundException::new);

        groupAssignment.setStatus(GroupAssignmentStatus.EXPIRED);

        groupAssignmentRepository.save(groupAssignment);
    }
}
