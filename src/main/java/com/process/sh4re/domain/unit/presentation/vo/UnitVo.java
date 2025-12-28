package com.process.sh4re.domain.unit.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record UnitVo(
        @NotNull(message = "아이디는 값이 있어야합니다.")
        Long id,
        @NotBlank(message = "제목은 값이 있어야합니다.")
        String title,
        @NotBlank(message = "설명은 값이 있어야합니다.")
        String description,
        @JsonProperty("order_index")
        @NotNull(message = "순서는 값이 있어야합니다.")
        Integer orderIndex
) {
}
