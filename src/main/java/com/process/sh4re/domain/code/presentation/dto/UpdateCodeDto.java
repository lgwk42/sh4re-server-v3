package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.domain.enums.LanguageType;
import lombok.Builder;

public class UpdateCodeDto {
    @Builder
    public record Request(
            String title,
            String language,
            String description,
            String code
    ) {
        public UpdateCodeData.Command toCommand(Actor actor, Long codeId) {
            return UpdateCodeData.Command.builder()
                    .actor(actor)
                    .codeId(codeId)
                    .title(this.title())
                    .language(this.language() != null ? LanguageType.fromString(this.language()) : null)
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
