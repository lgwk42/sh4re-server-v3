package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FindStudentAssignmentData;
import org.springframework.stereotype.Component;

@Component
public class FindStudentAssignmentUseCase {
    // 학생 과제 확인
    public FindStudentAssignmentData.Result findStudentAssignment(Long assignmentId, Long studentId) {
        return FindStudentAssignmentData.Result.builder().build();
    }
}
