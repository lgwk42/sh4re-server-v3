package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.enums.Theme;
import lombok.Builder;

public class ChangeThemeData {
    @Builder
    public record Command (
        Theme theme,
        Actor actor
    ) {
    }

    @Builder
    public record Result (
        Long userId,
        Theme theme
    ) {
    }
}
