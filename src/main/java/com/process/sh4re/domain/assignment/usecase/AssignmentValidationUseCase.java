package com.process.sh4re.domain.assignment.usecase;

import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.global.exception.AssignmentException;
import jakarta.persistence.Transient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

// 임시 코드
@Service
@RequiredArgsConstructor
public class AssignmentValidationUseCase {
    // Jpa 함수 호출
    private final AssignmentRepository assignmentRepository;

    @Transient
    public boolean isOverdue(Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new AssignmentException(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND));

        return assignment.getAssignmentDeadline() != null
                && assignment.getAssignmentDeadline().isBefore(LocalDateTime.now());
    }
}
