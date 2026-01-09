package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.DeleteCodeDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "선생님의 코드 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "코드 삭제를 성공했습니다.",
        "data": {
            "id": 1
        }
    }
""")
public class DeleteCodeByTeacherResponseDoc extends SuccessResponseDoc {

    @Schema(description = "삭제된 코드 정보")
    public DeleteCodeDto.Response data;

}
