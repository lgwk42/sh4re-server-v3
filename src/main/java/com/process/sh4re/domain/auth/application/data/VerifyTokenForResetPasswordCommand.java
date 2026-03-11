package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

@Builder
public record VerifyTokenForResetPasswordCommand(
        String email,
        String newPassword,
        String token
) {
}
