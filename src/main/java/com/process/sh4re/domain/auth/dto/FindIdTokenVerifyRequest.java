package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.global.annotation.ValidPassword;
import jakarta.validation.constraints.NotBlank;

public record FindIdTokenVerifyRequest(
        @NotBlank(message = "이메일 필수 입력 항목입니다.")
        @ValidPassword
        String email,

        @NotBlank(message = "토큰은 필수 입력 항목입니다.")
        @ValidPassword
        String token
) {
}
