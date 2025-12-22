package com.process.sh4re.domain.assignment.dto;

import jakarta.validation.constraints.NotNull;

public record DeleteAssignmentRequest(
        @NotNull(message = "과제 ID는 필수 입력값입니다.")
        Long assignmentId
) {
}