package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

public class CreateSubjectUnitDto {

    public record Request(
            @NotBlank(message = "단원 제목은 필수입니다.")
            String title,
            @NotBlank(message = "단원 설명은 필수입니다.")
            String description
    ) {
        public CreateSubjectUnitData.Command toCommand(Actor actor) {
            return CreateSubjectUnitData.Command.builder()
                    .actor(actor)
                    .title(title)
                    .description(description)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String title,
            @JsonProperty("order_index")
            Integer orderIndex
    ) {
    }
}
