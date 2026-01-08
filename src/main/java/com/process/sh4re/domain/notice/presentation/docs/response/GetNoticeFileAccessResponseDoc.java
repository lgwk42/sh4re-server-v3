package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeFileAccessDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 첨부 파일 접근 URL 발급 성공 응답", example = """
    {
        "success": true,
        "message": "첨부 파일 조회 URL을 성공적으로 발급했습니다.",
        "data": {
            "url": "https://example.com/files/access/1?token=abc123"
        }
    }
""")
public class GetNoticeFileAccessResponseDoc extends SuccessResponseDoc {

    @Schema(description = "첨부 파일 접근 URL 정보")
    public GetNoticeFileAccessDto.Response data;

    public GetNoticeFileAccessResponseDoc() {
        this.message = "첨부 파일 조회 URL을 성공적으로 발급했습니다.";
        this.success = true;
        
        this.data = GetNoticeFileAccessDto.Response.builder()
                .url("https://example.com/files/access/1?token=abc123")
                .build();
    }
}