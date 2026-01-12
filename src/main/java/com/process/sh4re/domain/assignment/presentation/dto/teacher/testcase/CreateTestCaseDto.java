package com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateTestCaseDto {
    public record Request(
            String input,
            String output,
            @JsonProperty("is_public")
            @NotNull(message = "공개 여부는 필수 입력값입니다.")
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
