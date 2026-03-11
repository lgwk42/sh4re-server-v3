package com.process.sh4re.domain.auth.presentation.docs.response;

import com.process.sh4re.domain.auth.presentation.dto.SignInResponse;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "로그인 성공 응답", example = """
    {
        "success": true,
        "message": "로그인을 성공했습니다.",
        "data": {
            "id": 1,
            "username": "student01",
            "email": "student01@example.com",
            "name": "김철수",
            "role": "STUDENT",
            "theme": "LIGHT"
        }
    }
""")
public class SignInResponseDoc extends SuccessResponseDoc {

    @Schema(description = "로그인 사용자 정보")
    public SignInResponse data;
}
