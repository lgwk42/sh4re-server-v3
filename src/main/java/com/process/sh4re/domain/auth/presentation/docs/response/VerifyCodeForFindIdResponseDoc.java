package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "아이디 찾기 인증 코드 검증 성공 응답", example = """
    {
        "success": true,
        "message": "아이디 찾기 인증 코드가 일치합니다."
    }
""")
public class VerifyCodeForFindIdResponseDoc extends SuccessResponseDoc {
}
