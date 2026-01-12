package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.HideCodeByTeacherDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "코드 숨김 처리 성공 응답", example = """
    {
        "success": true,
        "message": "코드 숨김 처리를 성공했습니다.",
        "data": {
            "id": 1,
            "is_hidden": true
        }
    }
""")
public class HideCodeByTeacherResponseDoc extends SuccessResponseDoc {

    @Schema(description = "숨김 처리된 코드 정보")
    public HideCodeByTeacherDto.Response data;

}
