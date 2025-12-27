package com.process.sh4re.domain.auth.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForResetPasswordData;
import jakarta.validation.constraints.NotBlank;

public class VerifyTokenForResetPasswordDto {
    public record Request(
            @NotBlank(message = "이메일은 필수 입력값입니다.")
            String email,
            @JsonProperty("new_password")
            @NotBlank(message = "비밀번호는 필수 입력값입니다.")
            String newPassword,
            @NotBlank(message = "토큰은 필수 입력값입니다.")
            String token
    ) {
        public VerifyTokenForResetPasswordData.Command toCommand() {
            return VerifyTokenForResetPasswordData.Command.builder()
                    .email(email)
                    .newPassword(newPassword)
                    .token(token)
                    .build();
        }
    }
}
