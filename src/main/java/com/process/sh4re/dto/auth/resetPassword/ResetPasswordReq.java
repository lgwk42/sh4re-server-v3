package com.process.sh4re.dto.auth.resetPassword;

import jakarta.validation.constraints.NotBlank;
import com.process.sh4re.validation.annotation.ValidPassword;

public record ResetPasswordReq(
    @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
    @ValidPassword
    String password,

    @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
    @ValidPassword
    String newPassword
) {}
