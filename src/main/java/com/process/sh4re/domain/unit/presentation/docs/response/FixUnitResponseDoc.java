package com.process.sh4re.domain.unit.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.unit.presentation.dto.FixUnitDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "소단원 수정 성공 응답", example = """
    {
        "success": true,
        "message": "소단원 수정을 성공했습니다.",
        "data": {
            "title": "정렬 (수정)",
            "description": "정렬 알고리즘 개요"
        }
    }
""")
public class FixUnitResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 소단원")
    public FixUnitDto.Response data;
}
