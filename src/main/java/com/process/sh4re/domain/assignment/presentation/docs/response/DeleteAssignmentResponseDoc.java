package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "과제 삭제를 성공했습니다."
    }
""")
public class DeleteAssignmentResponseDoc extends SuccessResponseDoc {
}
