package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.UploadAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UploadAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 업로드
    public UploadAssignmentData.Result uploadAssignment(UploadAssignmentData.Command command) {
        return UploadAssignmentData.Result.builder().build();
    }
}
