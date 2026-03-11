package com.process.sh4re.domain.auth.application.data;

import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import lombok.Builder;

@Builder
public record SignInResult(
        Long id,
        String username,
        String email,
        String name,
        Role role,
        Theme theme,
        String accessToken,
        String refreshToken
) {
}
