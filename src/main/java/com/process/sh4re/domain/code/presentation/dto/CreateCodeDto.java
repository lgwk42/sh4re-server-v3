package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.domain.enums.LanguageType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class CreateCodeDto {
    @Builder
    public record Request (
            @NotNull(message = "과목 ID는 필수 입력값입니다.")
            @JsonProperty("subject_id")
            Long subjectId,
            @NotBlank(message = "제목은 필수 입력값입니다.")
            String title,
            @NotBlank(message = "언어는 필수 입력값입니다.")
            String language,
            @NotBlank(message = "설명은 필수 입력값입니다.")
            String description,
            @NotBlank(message = "코드는 필수 입력값입니다.")
            String code
    ) {
        public CreateCodeData.Command toCommand(Actor actor) {
            return CreateCodeData.Command.builder()
                    .actor(actor)
                    .subjectId(this.subjectId())
                    .code(this.code())
                    .description(this.description())
                    .language(LanguageType.fromString(this.language()))
                    .title(this.title())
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