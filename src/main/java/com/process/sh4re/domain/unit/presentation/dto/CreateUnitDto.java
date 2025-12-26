package com.process.sh4re.domain.unit.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateUnitDto {
    public record Request(
            @NotBlank(message = "단원 제목은 필수입니다.")
            String title,
            @NotBlank(message = "단원 설명은 필수입니다.")
            String description,
            @JsonProperty("order_index")
            @NotNull(message = "단원 순서는 필수입니다.")
            Integer orderIndex
    ) {
        public CreateUnitData.Command toCommand() {
            return CreateUnitData.Command.builder()
                    .title(title)
                    .description(description)
                    .orderIndex(orderIndex)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String title
    ) {
    }
}
