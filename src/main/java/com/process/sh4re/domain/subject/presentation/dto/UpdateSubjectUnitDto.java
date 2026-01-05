package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import lombok.Builder;

public class UpdateSubjectUnitDto {
    public record Request(
            String title,
            String description,
            @JsonProperty("order_index")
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
