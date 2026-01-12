package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.LikeCodeDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "좋아요 상태 변경 성공 응답", example = """
    {
        "success": true,
        "message": "좋아요 상태 변경을 성공했습니다.",
        "data": {
            "id": 1,
            "is_liked": true,
            "like_count": 6
        }
    }
""")
public class LikeCodeResponseDoc extends SuccessResponseDoc {

    @Schema(description = "좋아요 상태 정보")
    public LikeCodeDto.Response data;

}
