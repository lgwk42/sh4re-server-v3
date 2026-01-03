package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.vo.legacy.ClassesVo;
import org.springframework.stereotype.Component;

@Component
public class FindDashboardClassesUseCase {
    // 전체 수업 조회
    public ClassesVo findDashboardClasses(Long subjectId) {
        return ClassesVo.builder().build();
    }
}
