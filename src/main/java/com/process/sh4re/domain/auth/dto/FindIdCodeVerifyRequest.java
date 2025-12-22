package com.process.sh4re.domain.auth.dto;

import com.process.sh4re.global.annotation.ValidPassword;
import jakarta.validation.constraints.NotBlank;

public record FindIdCodeVerifyRequest(
        @NotBlank(message = "이메일 필수 입력 항목입니다.")
        @ValidPassword
        String email,

        @NotBlank(message = "인증코드는 필수 입력 항목입니다.")
        @ValidPassword
        String code
) {
}
