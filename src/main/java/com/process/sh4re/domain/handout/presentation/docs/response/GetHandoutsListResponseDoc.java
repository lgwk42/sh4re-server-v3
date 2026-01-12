package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutsListDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 목록 조회 성공 응답", example = """
    {
        "success": true,
        "message": "수업자료 목록을 성공적으로 조회했습니다.",
        "data": {
            "content": [
                {
                    "id": 1,
                    "title": "수업자료 1",
                    "description": "설명",
                    "orderIndex": 1,
                    "attachedFiles": []
                }
            ],
            "page": 0,
            "size": 10,
            "totalElements": 1,
            "totalPages": 1
        }
    }
""")
public class GetHandoutsListResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수업자료 목록")
    public GetHandoutsListDto.Response data;
}
