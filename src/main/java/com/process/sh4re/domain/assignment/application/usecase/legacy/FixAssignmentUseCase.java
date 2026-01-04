package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FixAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 수정
    public FixAssignmentData.Result fixAssignment(Long id, FixAssignmentData.Command command) {
        return FixAssignmentData.Result.builder().build();
    }
}
