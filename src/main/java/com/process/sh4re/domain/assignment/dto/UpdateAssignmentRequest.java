package com.process.sh4re.domain.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record UpdateAssignmentRequest(
        @NotNull(message = "과제 ID는 필수 입력값입니다.")
        Long assignmentId,

        @NotBlank(message = "과제 제목은 필수 입력값입니다.")
        String assignmentTitle,

        @NotBlank(message = "과제 설명은 필수 입력값입니다.")
        String assignmentDescription,

        String assignmentInputExample,

        String assignmentOutputExample,

        @NotNull(message = "마감 기한은 필수 입력값입니다.")
        LocalDateTime assignmentDeadline,

        @NotNull(message = "단원 ID는 필수 입력값입니다.")
        Long unitId
) {
}