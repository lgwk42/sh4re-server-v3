package com.process.sh4re.domain.unit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUnitRequest(
        @NotNull(message = "과목 ID는 필수 입력값입니다.")
        Long subjectId,

        @NotBlank(message = "단원 제목은 필수 입력값입니다.")
        String title,

        @NotBlank(message = "설명은 필수 입력값입니다.")
        String description,

        @NotNull(message = "순서는 필수 입력값입니다.")
        Integer orderIndex
) {
}