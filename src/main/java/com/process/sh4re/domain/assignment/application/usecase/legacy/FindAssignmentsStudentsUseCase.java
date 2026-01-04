package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.vo.legacy.StudentsVo;
import org.springframework.stereotype.Component;

@Component
public class FindAssignmentsStudentsUseCase {
    // 학생의 과제 수행률 조회
    public StudentsVo findAssignmentsStudents(Integer classNumber, Long assignmentId) {
        return StudentsVo.builder().build();
    }
}
