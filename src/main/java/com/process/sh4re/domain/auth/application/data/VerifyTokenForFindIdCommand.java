package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

@Builder
public record VerifyTokenForFindIdCommand(
        String email,
        String token
) {
}
