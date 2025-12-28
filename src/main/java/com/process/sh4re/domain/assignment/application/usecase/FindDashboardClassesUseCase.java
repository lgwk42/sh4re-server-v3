package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.presentation.vo.ClassesVo;
import org.springframework.stereotype.Component;

@Component
public class FindDashboardClassesUseCase {
    // 전체 수업 조회
    public ClassesVo findDashboardClasses(Long subjectId) {
        return ClassesVo.builder().build();
    }
}
