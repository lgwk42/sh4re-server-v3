package com.process.sh4re.domain.unit.dto;

import jakarta.validation.constraints.NotNull;

public record DeleteUnitRequest(
        @NotNull(message = "단원 ID는 필수 입력값입니다.")
        Long id
) {
}