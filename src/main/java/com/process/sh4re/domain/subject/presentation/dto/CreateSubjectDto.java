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
            String description,
            @NotNull(message = "학년도는 필수 입력값입니다.")
            Integer year,
            @NotNull(message = "학년은 필수 입력값입니다.")
            Integer grade
    ) {
        public CreateSubjectData.Command toCommand(Actor actor) {
            return CreateSubjectData.Command.builder()
                    .actor(actor)
                    .name(this.name())
                    .description(this.description())
                    .year(this.year())
                    .grade(this.grade())
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade
    ) {
    }
}
