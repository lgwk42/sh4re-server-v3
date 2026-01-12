package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.DeleteHandoutDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "수업자료 삭제를 성공했습니다.",
        "data": {
            "id": 1
        }
    }
""")
public class DeleteHandoutResponseDoc extends SuccessResponseDoc {

    @Schema(description = "삭제된 수업자료 정보")
    public DeleteHandoutDto.Response data;
}
