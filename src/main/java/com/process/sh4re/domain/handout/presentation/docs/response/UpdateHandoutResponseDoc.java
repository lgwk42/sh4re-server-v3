package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.UpdateHandoutDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 수정 성공 응답", example = """
    {
        "success": true,
        "message": "수업자료를 성공적으로 수정했습니다.",
        "data": {
            "id": 1,
            "title": "수업자료 1 (수정)",
            "description": "수정된 설명",
            "subjectId": 2,
            "attachedFiles": [
                {
                    "id": 11,
                    "filename": "guide.pdf",
                    "contentType": "application/pdf",
                    "size": 204800,
                    "accessUrl": "https://files.example.com/guide.pdf"
                }
            ]
        }
    }
""")
public class UpdateHandoutResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 수업자료")
    public UpdateHandoutDto.Response data;
}
