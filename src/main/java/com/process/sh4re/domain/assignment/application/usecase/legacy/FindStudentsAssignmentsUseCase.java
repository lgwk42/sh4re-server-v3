package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.vo.legacy.AssignmentsVo;
import org.springframework.stereotype.Component;

@Component
public class FindStudentsAssignmentsUseCase {
    // 학생의 과제 수행률 조회
    public AssignmentsVo findStudentsAssignments(Long studentId) {
        return AssignmentsVo.builder().build();
    }
}
