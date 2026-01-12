package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "회원 탈퇴 성공 응답", example = """
    {
        "success": true,
        "message": "회원 탈퇴를 성공했습니다."
    }
""")
public class WithdrawUserResponseDoc extends SuccessResponseDoc {
}
