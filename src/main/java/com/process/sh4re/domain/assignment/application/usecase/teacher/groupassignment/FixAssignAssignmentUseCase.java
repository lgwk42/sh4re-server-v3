package com.process.sh4re.domain.assignment.application.usecase.teacher.groupassignment;

import com.process.sh4re.domain.assignment.application.data.teacher.groupassignment.FixAssignAssignmentData;
import com.process.sh4re.domain.assignment.domain.entity.GroupAssignment;
import com.process.sh4re.domain.assignment.exception.notfound.GroupAssignmentNotFoundException;
import com.process.sh4re.domain.assignment.policy.ModifyGroupAssignmentPolicy;
import com.process.sh4re.domain.assignment.repository.GroupAssignmentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class FixAssignAssignmentUseCase {
    private final GroupAssignmentRepository groupAssignmentRepository;
    private final ModifyGroupAssignmentPolicy modifyGroupAssignmentPolicy;

    // 과제 할당 수정
    public void fixAssignAssignment(FixAssignAssignmentData.Command command) {
        modifyGroupAssignmentPolicy.check(command.actor(), command.id());

        GroupAssignment groupAssignment = groupAssignmentRepository.findById(command.id())
                .orElseThrow(GroupAssignmentNotFoundException::new);

        groupAssignment.setDeadline(command.deadline());

        groupAssignmentRepository.save(groupAssignment);
    }
}
