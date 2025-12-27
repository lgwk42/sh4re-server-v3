package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 삭제
    public void deleteAssignment(Long id) {

    }
}
