package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.PresignAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PresignAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 업로드
    public PresignAssignmentData.Result presignAssignment(PresignAssignmentData.Command command) {
        return PresignAssignmentData.Result.builder().build();
    }
}
