package com.process.sh4re.domain.assignment.presentation.dto.legacy;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.teacher.CreateTestCaseData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateTestCaseDto {
    public record Request(
            String input,
            String output,
            @JsonProperty("is_public")
            Boolean isPublic
    ) {
        public CreateTestCaseData.Command toCommand(Actor actor, Long id) {
            return CreateTestCaseData.Command.builder()
                    .input(input)
                    .output(output)
                    .isPublic(isPublic)
                    .actor(actor)
                    .id(id)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String input,
            String output,
            @JsonProperty("is_public")
            Boolean isPublic
    ) {
    }
}
