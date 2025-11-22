package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.global.annotation.ValidPassword;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record FindIdTokenVerifyResponse(
        @NotBlank(message = "유저아이디는 필수 반환 항목입니다.")
        @ValidPassword
        String username
) {
        public static FindIdTokenVerifyResponse from(User user) {
                return FindIdTokenVerifyResponse.builder()
                        .username(user.getUserUsername())
                        .build();
        }
}
