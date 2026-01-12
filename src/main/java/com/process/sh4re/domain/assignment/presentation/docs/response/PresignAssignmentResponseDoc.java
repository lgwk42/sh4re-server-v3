package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.all.PresignAssignmentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 첨부 파일 업로드 URL 발급 성공 응답", example = """
    {
        "success": true,
        "message": "첨부 파일이 성공적으로 업로드됐습니다.",
        "data": {
            "upload_url": "https://s3.example.com/upload-url"
        }
    }
""")
public class PresignAssignmentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "업로드 URL 정보")
    public PresignAssignmentDto.Response data;
}
