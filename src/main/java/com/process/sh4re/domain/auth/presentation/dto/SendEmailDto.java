package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.SendEmailCommand;
import jakarta.validation.constraints.NotBlank;

public class SendEmailDto {
    public record Request(
            @NotBlank(message = "이메일은 필수 입력값 입니다.")
            String email
    ) {
        public SendEmailCommand toCommand() {
            return SendEmailCommand.builder()
                    .email(email)
                    .build();
        }
    }
}
