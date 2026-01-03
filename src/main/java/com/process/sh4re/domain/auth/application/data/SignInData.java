package com.process.sh4re.domain.auth.application.data;

import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class SignInData {
    @Builder
    public record Command(
            String username,
            String password
    ) {
    }

    @Builder
    public record Result(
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
}
