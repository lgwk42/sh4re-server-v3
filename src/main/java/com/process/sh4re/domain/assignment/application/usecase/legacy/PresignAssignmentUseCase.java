package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.PresignAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PresignAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 업로드
    public PresignAssignmentData.Result presignAssignment(PresignAssignmentData.Command command) {
        return PresignAssignmentData.Result.builder().build();
    }
}
