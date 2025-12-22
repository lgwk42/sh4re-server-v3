package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.User;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record RegisterResponse(
        @NotNull(message = "유저 아이디는 필수 반환값입니다.")
        Long userId
) {
    public static RegisterResponse from(User user) {
        return RegisterResponse.builder()
                .userId(user.getUserId())
                .build();
    }
}