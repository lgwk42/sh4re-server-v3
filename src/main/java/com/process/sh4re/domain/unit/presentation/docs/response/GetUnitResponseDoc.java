package com.process.sh4re.domain.unit.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.unit.vo.UnitVo;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "소단원 단건 조회 성공 응답", example = """
    {
        "success": true,
        "message": "소단원 조회를 성공했습니다.",
        "data": {
            "id": 1,
            "title": "정렬",
            "description": "정렬 알고리즘",
            "order_index": 1
        }
    }
""")
public class GetUnitResponseDoc extends SuccessResponseDoc {

    @Schema(description = "소단원 정보")
    public UnitVo data;
}
