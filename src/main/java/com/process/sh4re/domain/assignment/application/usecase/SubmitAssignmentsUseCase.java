package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.SubmitAssignmentsData;
import org.springframework.stereotype.Service;

@Service
public class SubmitAssignmentsUseCase {
    // 과제 제출
    public SubmitAssignmentsData.Result submitAssignments(Long id, SubmitAssignmentsData.Command command) {
        return SubmitAssignmentsData.Result.builder().build();
    }
}
