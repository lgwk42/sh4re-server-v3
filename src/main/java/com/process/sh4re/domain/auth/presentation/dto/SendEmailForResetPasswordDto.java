package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.SendEmailForResetPasswordData;
import jakarta.validation.constraints.NotBlank;

public class SendEmailForResetPasswordDto {
    public record Request(
            @NotBlank(message = "이메일은 필수 입력값 입니다.")
            String email
    ) {
        public SendEmailForResetPasswordData.Command toCommand() {
            return SendEmailForResetPasswordData.Command.builder()
                    .email(email)
                    .build();
        }
    }
}
