package com.process.sh4re.domain.auth.presentation.dto;

import com.process.sh4re.domain.auth.application.data.SignInData;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.domain.user.domain.enums.Theme;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class SignInDto {
    public record Request(
            @NotNull(message = "유저 아이디는 필수 입력값입니다.")
            String username,
            @NotNull(message = "비밀번호는 필수 입력값입니다.")
            String password
    ) {
        public SignInData.Command toCommand() {
            return SignInData.Command.builder()
                    .username(username)
                    .password(password)
                    .build();
        }
    }

    @Builder
    public record Response(
            Long id,
            String username,
            String email,
            String name,
            String role,
            String theme
    ) {
    }
}
