package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "아이디 찾기 인증 토큰 검증 요청", example = """
    {
        "email": "student01@example.com",
        "token": "find-id-token"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class VerifyTokenForFindIdRequestDoc {
    @Schema(description = "이메일")
    private String email;

    @Schema(description = "토큰")
    private String token;
}
