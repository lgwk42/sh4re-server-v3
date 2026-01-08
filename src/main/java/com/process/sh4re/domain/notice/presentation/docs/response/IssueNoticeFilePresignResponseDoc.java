package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.notice.presentation.dto.IssueNoticeFilePresignDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 첨부 파일 업로드 URL 발급 성공 응답", example = """
    {
        "success": true,
        "message": "첨부 파일 업로드 URL을 성공적으로 발급했습니다.",
        "data": {
            "uploadUrl": "https://example.com/files/upload/1?token=xyz789"
        }
    }
""")
public class IssueNoticeFilePresignResponseDoc extends SuccessResponseDoc {

    @Schema(description = "첨부 파일 업로드 URL 정보")
    public IssueNoticeFilePresignDto.Response data;

    public IssueNoticeFilePresignResponseDoc() {
        this.message = "첨부 파일 업로드 URL을 성공적으로 발급했습니다.";
        this.success = true;
        
        this.data = IssueNoticeFilePresignDto.Response.builder()
                .uploadUrl("https://example.com/files/upload/1?token=xyz789")
                .build();
    }
}