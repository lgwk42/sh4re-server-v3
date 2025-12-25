package com.process.sh4re.domain.auth.application.data;

import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class SignInData {
    @Builder
    public record Command(
            @NotBlank(message = "유저 아이디는 필수 입력값입니다.")
            String username,
            @NotBlank(message = "비밀번호는 필수 입력값입니다.")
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
            Theme theme
    ) {
    }
}
