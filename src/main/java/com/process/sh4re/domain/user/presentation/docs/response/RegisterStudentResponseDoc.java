package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "학생 등록 성공 응답", example = """
    {
        "success": true,
        "message": "학생 정보가 성공적으로 등록되었습니다."
    }
""")
public class RegisterStudentResponseDoc extends SuccessResponseDoc {
}
