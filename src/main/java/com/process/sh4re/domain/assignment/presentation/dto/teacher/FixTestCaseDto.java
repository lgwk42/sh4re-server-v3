package com.process.sh4re.domain.assignment.presentation.dto.teacher;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.teacher.CreateTestCaseData;
import com.process.sh4re.domain.assignment.application.data.teacher.FixTestCaseData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class FixTestCaseDto {
    public record Request(
            String input,
            String output,
            @JsonProperty("is_public")
            @NotNull(message = "공개 여부는 필수 입력값입니다.")
            Boolean isPublic
    ) {
        public FixTestCaseData.Command toCommand(Actor actor, Long id) {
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
            String input,
            String output,
            @JsonProperty("is_public")
            Boolean isPublic
    ) {
    }
}
