package com.process.sh4re.domain.auth.presentation.dto;

import lombok.Builder;

@Builder
public record SignInResponse(
        Long id,
        String username,
        String email,
        String name,
        String role,
        String theme
) {
}
