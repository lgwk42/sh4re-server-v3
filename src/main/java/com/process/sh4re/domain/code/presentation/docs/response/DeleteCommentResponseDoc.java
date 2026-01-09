package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.DeleteCommentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "댓글 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "댓글 삭제를 성공했습니다.",
        "data": {
            "id": 1
        }
    }
""")
public class DeleteCommentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "삭제된 댓글 정보")
    public DeleteCommentDto.Response data;

}
