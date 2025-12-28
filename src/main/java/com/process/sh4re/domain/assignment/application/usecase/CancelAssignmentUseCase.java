package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
.springframework.stereotype.Service;

@Component
@RequiredArgsConstructor
public class CancelAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 제출 취소
    public CancelAssignmentsData.Result cancelAssignment(Long id) {
        return CancelAssignmentsData.Result.builder().build();
    }
}
