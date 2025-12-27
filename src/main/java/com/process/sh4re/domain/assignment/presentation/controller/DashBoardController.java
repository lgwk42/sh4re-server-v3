package com.process.sh4re.domain.assignment.presentation.controller;

import com.process.sh4re.domain.assignment.application.usecase.FindDashboardClassesUseCase;
import com.process.sh4re.domain.assignment.presentation.vo.Classes;
import com.process.sh4re.global.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardController {
    private final FindDashboardClassesUseCase findDashboardClassesUseCase;

    @GetMapping("/classes")
    public ResponseEntity<ApiResponse<Classes>> findDashboardClasses(
            @ModelAttribute Long subjectId
    ) {
        Classes classes = findDashboardClassesUseCase.findDashboardClasses(subjectId);

        return ResponseEntity.ok(ApiResponse.success(classes, "반별 종홥 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK));
    }
}
