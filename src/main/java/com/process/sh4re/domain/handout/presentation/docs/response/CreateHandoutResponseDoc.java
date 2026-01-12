package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 생성 성공 응답", example = """
    {
        "success": true,
        "message": "수업자료를 성공적으로 생성했습니다.",
        "data": {
            "id": 1,
            "title": "수업자료 1",
            "description": "수업자료 설명",
            "subjectId": 2,
            "attachedFiles": [
                {
                    "id": 10,
                    "filename": "guide.pdf",
                    "contentType": "application/pdf",
                    "size": 204800,
                    "accessUrl": "https://files.example.com/guide.pdf"
                }
            ]
        }
    }
""")
public class CreateHandoutResponseDoc extends SuccessResponseDoc {

    @Schema(description = "생성된 수업자료")
    public CreateHandoutDto.Response data;
}
