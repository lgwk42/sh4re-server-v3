package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "비밀번호 재설정 토큰 검증 요청", example = """
    {
        "email": "student01@example.com",
        "new_password": "NewP@ssw0rd!",
        "token": "reset-token-value"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class VerifyTokenForResetPasswordRequestDoc {
    @Schema(description = "이메일")
    private String email;

    @Schema(description = "새 비밀번호")
    private String new_password;

    @Schema(description = "토큰")
    private String token;
}
