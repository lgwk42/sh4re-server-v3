package com.process.sh4re.domain.code.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.domain.enums.LanguageType;
import lombok.Builder;

public class CreateCodeData {
    @Builder
    public record Command(
            Actor actor,
            Long subjectId,
            String title,
            LanguageType language,
            String description,
            String code
    ) {
    }

    @Builder
    public record Result(
            Long codeId,
            String title,
            LanguageType language,
            String description,
            Long subjectId
    ) {
    }

}
