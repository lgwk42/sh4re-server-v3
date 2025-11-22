package com.process.sh4re.domain.auth.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Map;

@Builder
public record LoginResponse(
        @NotNull(message = "액세스 토큰은 필수 반환값입니다.")
        String accessToken,

        @NotNull(message = "리프레시 토큰은 필수 반환값입니다.")
        String refreshToken
) {
//         한 객체에 존재하지 않아서 일단 이렇게 둠
        public static LoginResponse from(Map<String, String> response) {
                Map.Entry<String, String> entry = response.entrySet().iterator().next();
                String accessToken = entry.getKey();
                String refreshToken = response.get(accessToken);

                return LoginResponse.builder()
                        .accessToken(accessToken)
                        .refreshToken(refreshToken)
                        .build();
        }
}