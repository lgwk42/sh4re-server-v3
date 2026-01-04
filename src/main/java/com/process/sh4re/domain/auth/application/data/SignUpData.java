package com.process.sh4re.domain.auth.application.data;

import lombok.Builder;

public class SignUpData {
    @Builder
    public record Command(
            String username,
            String password,
            String email,
            String name,
            Integer grade,
            Integer classNumber,
            Integer studentNumber
    ) {}

    @Builder
    public record Result(
        Long userId
    ) {}
}
