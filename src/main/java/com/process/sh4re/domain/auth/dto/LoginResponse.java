package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.User;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

//
// 사라질 DTO
//


@Builder
public record LoginResponse(
        @NotNull(message = "액세스 토큰은 필수 반환값입니다.")
        String accessToken,

        @NotNull(message = "리프레시 토큰은 필수 반환값입니다.")
        String refreshToken
) {
        // 한 객체에 존재하지 않아서 일단 이렇게 둠
//        public static LoginResponse from(User user) {
//                return LoginResponse.builder()
//                        .accessToken(user.getAccessToken())
//                        .build();
//        }
}