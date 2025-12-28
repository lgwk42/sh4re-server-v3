package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UnitVo(
        @NotNull(message = "단원 ID는 필수입니다.")
        Long id,
        @NotBlank(message = "단원 이름은 필수입니다.")
        String name,
        @JsonProperty("order_index")
        @NotNull(message = "단원 순서는 필수입니다.")
        Integer orderIndex
) {
}
