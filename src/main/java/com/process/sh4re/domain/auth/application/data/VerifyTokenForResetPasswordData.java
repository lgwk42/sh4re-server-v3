package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

public class VerifyTokenForResetPasswordData {
    @Builder
    public record Command(
            String email,
            String newPassword,
            String token
    ) {
    }
}
