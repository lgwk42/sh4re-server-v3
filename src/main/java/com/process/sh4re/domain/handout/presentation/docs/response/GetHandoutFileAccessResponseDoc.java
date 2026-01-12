package com.process.sh4re.domain.handout.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutFileAccessDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "수업자료 첨부 파일 접근 URL 발급 성공 응답", example = """
    {
        "success": true,
        "message": "첨부 파일 조회 URL을 성공적으로 발급했습니다.",
        "data": {
            "id": 10,
            "filename": "guide.pdf",
            "contentType": "application/pdf",
            "size": 204800,
            "downloadUrl": "https://files.example.com/download"
        }
    }
""")
public class GetHandoutFileAccessResponseDoc extends SuccessResponseDoc {

    @Schema(description = "접근 URL 정보")
    public GetHandoutFileAccessDto.Response data;
}
