package com.process.sh4re.domain.unit.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.unit.vo.UnitsVo;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "소단원 목록 조회 성공 응답", example = """
    {
        "success": true,
        "message": "소단원 조회를 성공했습니다.",
        "data": {
            "units": [
                {
                    "id": 1,
                    "title": "정렬",
                    "description": "정렬 알고리즘",
                    "order_index": 1
                }
            ]
        }
    }
""")
public class GetUnitsResponseDoc extends SuccessResponseDoc {

    @Schema(description = "소단원 목록")
    public UnitsVo data;
}
