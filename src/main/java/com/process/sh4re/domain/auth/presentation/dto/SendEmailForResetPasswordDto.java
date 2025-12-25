package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.SendEmailFromResetPasswordData;
import jakarta.validation.constraints.NotBlank;

public class SendEmailForResetPasswordDto {
    public record Request(
            @NotBlank(message = "이메일은 필수 입력값 입니다.")
            String email
    ) {
        public SendEmailFromResetPasswordData.Command toCommand() {
            return SendEmailFromResetPasswordData.Command.builder()
                    .email(email)
                    .build();
        }
    }
}
