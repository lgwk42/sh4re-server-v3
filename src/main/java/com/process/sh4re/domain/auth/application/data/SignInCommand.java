package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

@Builder
public record SignInCommand(
        String username,
        String password
) {
}
