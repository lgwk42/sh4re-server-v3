package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "아이디 찾기 이메일 발송 성공 응답", example = """
    {
        "success": true,
        "message": "아이디 찾기 인증 코드를 이메일로 발송했습니다."
    }
""")
public class SendFindIdEmailResponseDoc extends SuccessResponseDoc {
}
