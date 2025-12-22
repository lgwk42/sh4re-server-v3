package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.UserRefreshToken;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record RefreshTokenResponse(
        @NotNull(message = "리프레쉬 토큰은 필수 반환값입니다.")
        String refreshToken
) {
        public static RefreshTokenResponse from(UserRefreshToken userRefreshToken) {
                return RefreshTokenResponse.builder()
                        .refreshToken(userRefreshToken.getUserRefreshToken())
                        .build();
        }
}
