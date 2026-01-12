package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "학생 정보 수정 성공 응답", example = """
    {
        "success": true,
        "message": "학생 정보가 성공적으로 수정되었습니다."
    }
""")
public class EditStudentResponseDoc extends SuccessResponseDoc {
}
