package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.VerifyTokenForFindIdCommand;
import jakarta.validation.constraints.NotBlank;

public class VerifyTokenForFindIdDto {
    public record Request(
            @NotBlank(message = "이메일은 필수 입력값입니다.")
            String email,
            @NotBlank(message = "토큰은 필수 입력값입니다.")
            String token
    ) {
        public VerifyTokenForFindIdCommand toCommand() {
            return VerifyTokenForFindIdCommand.builder()
                    .email(email)
                    .token(token)
                    .build();
        }
    }
}
