package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "아이디 찾기 인증 코드 검증 요청", example = """
    {
        "email": "student01@example.com",
        "code": "123456"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class VerifyCodeForFindIdRequestDoc {
    @Schema(description = "이메일")
    private String email;

    @Schema(description = "인증 코드")
    private String code;
}
