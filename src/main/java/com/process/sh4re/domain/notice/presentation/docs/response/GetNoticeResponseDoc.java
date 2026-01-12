package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.notice.presentation.dto.GetNoticeDto;
import com.process.sh4re.domain.notice.vo.AttachedFileVo;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(description = "공지사항 상세 조회 성공 응답", example = """
    {
        "success": true,
        "message": "공지 조회를 성공했습니다.",
        "data": {
            "id": 1,
            "title": "2학기 기말고사 안내",
            "content": "2학기 기말고사 일정을 안내합니다. 시험 기간은 12월 15일부터 12월 20일까지입니다.",
            "author": "김교사",
            "attachedFiles": [
                {
                    "id": 1,
                    "title": "기말고사_시간표.pdf",
                    "url": "https://example.com/files/1"
                }
            ],
            "createdAt": "2023-12-01T09:00:00Z"
        }
    }
""")
public class GetNoticeResponseDoc extends SuccessResponseDoc {

    @Schema(description = "공지사항 상세 정보")
    public GetNoticeDto.Response data;

    public GetNoticeResponseDoc() {
        this.message = "공지 조회를 성공했습니다.";
        this.success = true;
        
        this.data = GetNoticeDto.Response.builder()
                .id(1L)
                .title("2학기 기말고사 안내")
                .content("2학기 기말고사 일정을 안내합니다. 시험 기간은 12월 15일부터 12월 20일까지입니다.")
                .author("김교사")
                .attachedFiles(List.of(
                        AttachedFileVo.builder()
                                .id(1L)
                                .title("기말고사_시간표.pdf")
                                .url("https://example.com/files/1")
                                .build()
                ))
                .createdAt(Instant.parse("2023-12-01T09:00:00Z"))
                .build();
    }
}