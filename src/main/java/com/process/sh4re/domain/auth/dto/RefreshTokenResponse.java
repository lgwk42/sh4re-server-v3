package com.process.sh4re.domain.auth.dto;

import jakarta.validation.constraints.NotNull;

public record RefreshTokenResponse(
        @NotNull(message = "리프레쉬 토큰은 필수 반환값입니다.")
        String accessToken
) {
}
