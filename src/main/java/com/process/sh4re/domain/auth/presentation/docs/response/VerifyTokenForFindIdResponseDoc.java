package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "아이디 찾기 인증 토큰 검증 성공 응답", example = """
    {
        "success": true,
        "message": "아아디 찾기 인증 토큰이 일치합니다."
    }
""")
public class VerifyTokenForFindIdResponseDoc extends SuccessResponseDoc {
}
