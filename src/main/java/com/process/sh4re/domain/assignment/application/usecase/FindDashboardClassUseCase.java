package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.presentation.vo.AssignmentsVo;
import org.springframework.stereotype.Component;

@Component
public class FindDashboardClassUseCase {
    // 대시보드 수업 조회
    public AssignmentsVo findDashboardClassUseCase(Integer classNumber, Long subjectId) {
        return AssignmentsVo.builder().build();
    }
}
