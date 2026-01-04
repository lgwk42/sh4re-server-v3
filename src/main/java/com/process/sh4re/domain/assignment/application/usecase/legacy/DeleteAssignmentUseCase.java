package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 삭제
    public void deleteAssignment(Long id) {

    }
}
