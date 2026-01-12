package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "코드 수정 성공 응답", example = """
    {
        "success": true,
        "message": "코드 수정을 성공했습니다.",
        "data": {
            "id": 1,
            "title": "웹기 수행평가 프로젝트 (수정)",
            "language": "JavaScript",
            "description": "지역 노인을 위한 서비스 (업데이트)",
            "subject_id": 2
        }
    }
""")
public class UpdateCodeResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 코드 정보")
    public UpdateCodeDto.Response data;

}
