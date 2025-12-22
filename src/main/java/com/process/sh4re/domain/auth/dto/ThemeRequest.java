package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.Theme;
import jakarta.validation.constraints.NotNull;

public record ThemeRequest(
        @NotNull
        Theme theme
) {
}
