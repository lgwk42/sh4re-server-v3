package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.presentation.vo.StudentsVo;
import org.springframework.stereotype.Service;

@Service
public class FindStudentAssignmentUseCase {
    // 학생의 과제 수행률 조회
    public StudentsVo findStudentAssignment(Integer classNumber, Long assignmentId) {
        return StudentsVo.builder().build();
    }
}
