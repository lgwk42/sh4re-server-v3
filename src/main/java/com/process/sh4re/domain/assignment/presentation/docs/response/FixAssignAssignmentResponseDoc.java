package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "그룹 과제 할당 수정 성공 응답", example = """
    {
        "success": true,
        "message": "과제 할당 정보가 성공적으로 수정되었습니다."
    }
""")
public class FixAssignAssignmentResponseDoc extends SuccessResponseDoc {
}
