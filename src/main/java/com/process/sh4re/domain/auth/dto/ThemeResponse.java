package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.Theme;
import com.process.sh4re.domain.auth.domain.User;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record ThemeResponse(
        @NotNull
        Theme theme
) {
    private static ThemeResponse from(User user) {
        return ThemeResponse.builder()
                .theme(user.getUserTheme())
                .build();
    }
}
