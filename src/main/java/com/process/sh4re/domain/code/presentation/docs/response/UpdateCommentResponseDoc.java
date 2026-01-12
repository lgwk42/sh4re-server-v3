package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.UpdateCommentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "댓글 수정 성공 응답", example = """
    {
        "success": true,
        "message": "댓글 수정을 성공했습니다.",
        "data": {
            "id": 1,
            "content": "수정된 댓글입니다."
        }
    }
""")
public class UpdateCommentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 댓글 정보")
    public UpdateCommentDto.Response data;

}
