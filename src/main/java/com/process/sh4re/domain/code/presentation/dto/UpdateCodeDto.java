package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

public class UpdateCodeDto {
    @Builder
    public record Request(
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            @NotBlank(message = "언어는 필수 입력값입니다.")
            String language,
            @NotBlank(message = "설명은 필수 입력값입니다.")
            String description,
            @NotBlank(message = "코드는 필수 입력값입니다.")
            String code
    ) {
        public UpdateCodeData.Command toCommand(Actor actor, Long codeId) {
            return UpdateCodeData.Command.builder()
                    .actor(actor)
                    .codeId(codeId)
                    .title(this.title())
                    .language(this.language())
                    .description(this.description())
                    .code(this.code())
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String title,
            String language,
            String description,
            @JsonProperty("subject_id")
            Long subjectId
    ) {}
}
