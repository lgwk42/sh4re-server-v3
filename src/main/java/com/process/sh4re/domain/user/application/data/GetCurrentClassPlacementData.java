package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import lombok.Builder;

public class GetCurrentClassPlacementData {

    @Builder
    public record Command(
        Actor actor
    ) {}

    @Builder
    public record Result(
        Long userId,
        ClassPlacement classPlacement
    ) {}
}
