package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindUnitAssignmentsUseCase {
    private final AssignmentRepository assignmentRepository;

    // 단원 과제 조회
    public FindUnitAssignmentsData.Result findUnitAssignments() {
        return FindUnitAssignmentsData.Result.builder().build();
    }
}
