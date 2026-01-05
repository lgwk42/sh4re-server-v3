package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class UpdateSubjectUnitDto {
    public record Request(
            @NotBlank(message = "단원 제목은 비어 있을 수 없습니다.")
            String title,
            @NotBlank(message = "단원 설명은 비어 있을 수 없습니다.")
            String description,
            @JsonProperty("order_index")
            @NotNull(message = "단원 순서는 필수입니다.")
            Integer orderIndex
    ) {
        public UpdateSubjectUnitData.Command toCommand(Actor actor) {
            return UpdateSubjectUnitData.Command.builder()
                    .actor(actor)
                    .title(title)
                    .description(description)
                    .orderIndex(orderIndex)
                    .build();
        }
    }

    @Builder
    public record Response(
            String title,
            String description,
            @JsonProperty("order_index")
            Integer orderIndex
    ) {
    }
}
