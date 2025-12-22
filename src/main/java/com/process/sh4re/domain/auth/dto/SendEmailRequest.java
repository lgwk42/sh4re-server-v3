package com.process.sh4re.domain.auth.dto;

import jakarta.validation.constraints.NotBlank;
public record SendEmailRequest(
        @NotBlank(message = "이메일은 필수 입력값입니다.")
        String email
) {
}
