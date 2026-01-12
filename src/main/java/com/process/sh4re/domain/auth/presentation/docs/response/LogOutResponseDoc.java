package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "로그아웃 성공 응답", example = """
    {
        "success": true,
        "message": "로그아웃에 성공했습니다."
    }
""")
public class LogOutResponseDoc extends SuccessResponseDoc {
}
