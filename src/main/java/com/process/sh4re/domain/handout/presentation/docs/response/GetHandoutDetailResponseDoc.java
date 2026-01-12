package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutDetailDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 상세 조회 성공 응답", example = """
    {
        "success": true,
        "message": "수업자료 상세 조회를 성공했습니다.",
        "data": {
            "id": 1,
            "title": "수업자료 1",
            "description": "설명",
            "attachedFiles": [
                {
                    "id": 10,
                    "filename": "guide.pdf",
                    "contentType": "application/pdf",
                    "size": 204800,
                    "accessUrl": "https://files.example.com/guide.pdf"
                }
            ],
            "authorId": 5,
            "createdAt": "2026-01-07T12:34:56",
            "updatedAt": "2026-01-07T12:34:56",
            "subject": {
                "id": 2,
                "name": "웹 프로그래밍",
                "classNumber": 1
            }
        }
    }
""")
public class GetHandoutDetailResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수업자료 상세")
    public GetHandoutDetailDto.Response data;
}
