package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "토큰 재발급 성공 응답", example = """
    {
        "success": true,
        "message": "토큰 재발급을 성공했습니다."
    }
""")
public class RefreshResponseDoc extends SuccessResponseDoc {
}
