package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.CreateAssignmentData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateAssignmentUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 생성
    public CreateAssignmentData.Result createAssignment(CreateAssignmentData.Command command) {
        return CreateAssignmentData.Result.builder().build();
    }
}
