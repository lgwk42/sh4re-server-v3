package com.process.sh4re.domain.unit.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "소단원 생성 성공 응답", example = """
    {
        "success": true,
        "message": "소단원 생성을 성공했습니다.",
        "data": {
            "id": 1,
            "title": "정렬"
        }
    }
""")
public class CreateUnitResponseDoc extends SuccessResponseDoc {

    @Schema(description = "생성된 소단원")
    public CreateUnitDto.Response data;
}
