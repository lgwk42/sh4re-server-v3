package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "댓글 등록 성공 응답", example = """
    {
        "success": true,
        "message": "댓글 등록을 성공했습니다.",
        "data": {
            "id": 1,
            "content": "좋은 코드네요!"
        }
    }
""")
public class CreateCommentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "등록된 댓글 정보")
    public CreateCommentDto.Response data;

}
