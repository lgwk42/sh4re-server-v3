package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "비밀번호 재설정 성공 응답", example = """
    {
        "success": true,
        "message": "비밀번호 변경에 성공했습니다."
    }
""")
public class VerifyTokenForResetPasswordResponseDoc extends SuccessResponseDoc {
}
