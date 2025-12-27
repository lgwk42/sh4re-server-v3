package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

public class VerifyTokenForFindIdData {
    @Builder
    public record Command(
            String email,
            String token
    ) {
    }
}
