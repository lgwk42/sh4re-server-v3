package com.process.sh4re.domain.user.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class ChangeThemeDto {
    public record Request (
        @NotNull(message = "theme은 필수 입력 값입니다.")
        Theme theme
    ) {
        public ChangeThemeData.Command toCommand(Actor actor) {
            return ChangeThemeData.Command.builder()
                .theme(theme)
                .actor(actor)
                .build();
        }
    };

    @Builder
    public record Response (
        String theme
    ) {
    }
}
