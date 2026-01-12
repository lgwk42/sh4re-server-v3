package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "로그인 요청", example = """
    {
        "username": "student01",
        "password": "P@ssw0rd!"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class SignInRequestDoc {
    @Schema(description = "아이디")
    private String username;

    @Schema(description = "비밀번호")
    private String password;
}
