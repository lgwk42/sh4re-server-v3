package com.process.sh4re.domain.assignment.application.usecase.teacher.assignment;

import com.process.sh4re.domain.assignment.application.data.teacher.assignment.FixAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 수정
    public FixAssignmentData.Result fixAssignment(FixAssignmentData.Command command) {
        return FixAssignmentData.Result.builder().build();
    }
}
