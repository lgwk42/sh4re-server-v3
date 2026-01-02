package com.process.sh4re.domain.code.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class UpdateCodeData {
    @Builder
    public record Command(
            Actor actor,
            Long codeId,
            String title,
            String language,
            String description,
            String code
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title,
            String language,
            String description,
            Long subjectId
    ) {}
}
