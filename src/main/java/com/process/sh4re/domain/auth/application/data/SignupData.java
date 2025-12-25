package com.process.sh4re.domain.auth.application.data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public class SignupData {
    @Builder
    public record Command(
            @NotBlank(message = "유저 아이디는 필수 입력값입니다.")
            String username,
            @NotBlank(message = "비밀번호는 필수 입력값입니다.")
            String password,
            @NotBlank(message = "이메일은 필수 입력값입니다.")
            String email,
            @NotBlank(message = "이름은 필수 입력값입니다.")
            String name,
            @NotNull(message = "학년은 필수 입력값입니다.")
            Integer grade,
            @NotNull(message = "반 번호는 필수 입력값입니다.")
            Integer classNumber,
            @NotNull(message = "학번은 필수 입력값입니다.")
            Integer studentNumber,
            @NotBlank(message = "학교 코드 필수 입력값입니다.")
            String schoolCode
    ) {
    }
}
