package com.process.sh4re.domain.code.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class CreateCommentData {
    @Builder
    public record Command(
            Actor actor,
            Long codeId,
            String content
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String content
    ) {

    }
}
