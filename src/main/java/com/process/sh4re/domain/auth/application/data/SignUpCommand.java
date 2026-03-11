package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

@Builder
public record SignUpCommand(
        String username,
        String password,
        String email,
        String name,
        Integer grade,
        Integer classNumber,
        Integer studentNumber
) {
}
