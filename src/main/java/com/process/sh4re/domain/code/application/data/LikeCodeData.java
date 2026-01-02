package com.process.sh4re.domain.code.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class LikeCodeData {
    @Builder
    public record Command(
            Actor actor,
            Long codeId
    ) {
    }

    @Builder
    public record Result(
            Long id,
            Boolean isLiked,
            Integer likeCount
    ) {
    }

}
