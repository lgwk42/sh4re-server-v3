package com.process.sh4re.domain.user.application.data;

import lombok.Builder;

public class WithdrawUserData {
    @Builder
    public record Command (
        Long userId
    ) {
    }

    @Builder
    public record Result (
        Long userId
    ) {
    }
}
