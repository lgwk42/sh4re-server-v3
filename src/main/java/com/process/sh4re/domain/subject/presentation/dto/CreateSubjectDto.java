package com.process.sh4re.domain.subject.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateSubjectDto {
    @Builder
    public record Request(
            @NotBlank(message = "과목 이름은 필수 입력값입니다.")
            String name,
            @NotBlank(message = "과목 설명은 필수 입력값입니다.")
            String description
    ) {
        public CreateSubjectData.Command toCommand(Actor actor) {
            return CreateSubjectData.Command.builder()
                    .actor(actor)
                    .name(this.name())
                    .description(this.description())
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String name,
            String description
    ) {
    }
}
