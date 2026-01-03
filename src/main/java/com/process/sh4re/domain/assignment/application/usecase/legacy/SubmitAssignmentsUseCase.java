package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import org.springframework.stereotype.Component;

@Component
public class SubmitAssignmentsUseCase {
    // 과제 제출
    public SubmitAssignmentsData.Result submitAssignments(Long id, SubmitAssignmentsData.Command command) {
        return SubmitAssignmentsData.Result.builder().build();
    }
}
