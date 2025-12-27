package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.presentation.vo.Classes;
import org.springframework.stereotype.Service;

@Service
public class FindDashboardClassesUseCase {
    // 전체 수업 조회
    public Classes findDashboardClasses(Long subjectId) {
        return Classes.builder().build();
    }
}
