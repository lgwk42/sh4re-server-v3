package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.VerifyCodeForFindIdCommand;
import jakarta.validation.constraints.NotBlank;

public record VerifyCodeForFindIdRequest(
        @NotBlank(message = "이메일은 필수 입력값입니다.")
        String email,
        @NotBlank(message = "코드는 필수 입력값입니다.")
        String code
) {
    public VerifyCodeForFindIdCommand toCommand() {
        return VerifyCodeForFindIdCommand.builder()
                .email(email)
                .code(code)
                .build();
    }
}
