package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.vo.legacy.AssignmentsVo;
import org.springframework.stereotype.Component;

@Component
public class FindDashboardClassUseCase {
    // 대시보드 수업 조회
    public AssignmentsVo findDashboardClassUseCase(Integer classNumber, Long subjectId) {
        return AssignmentsVo.builder().build();
    }
}
