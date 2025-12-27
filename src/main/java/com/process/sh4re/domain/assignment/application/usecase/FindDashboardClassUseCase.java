package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.presentation.vo.AssignmentVo;
import org.springframework.stereotype.Service;

@Service
public class FindDashboardClassUseCase {
    // 대시보드 수업 조회
    public AssignmentVo findDashboardClassUseCase(Integer classNumber, Long subjectId) {
        return AssignmentVo.builder().build();
    }
}
