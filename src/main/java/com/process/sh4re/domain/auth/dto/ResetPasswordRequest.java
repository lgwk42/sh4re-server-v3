package com.process.sh4re.domain.auth.dto;

import jakarta.validation.constraints.NotBlank;
import com.process.sh4re.global.annotation.ValidPassword;

public record ResetPasswordRequest(
        @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
        @ValidPassword
        String password,

        @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
        @ValidPassword
        String newPassword
) {
}
