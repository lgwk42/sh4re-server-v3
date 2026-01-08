package com.process.sh4re.domain.notice.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.notice.presentation.dto.GetAllNoticesDto;
import com.process.sh4re.domain.notice.vo.AttachedFileVo;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

@Schema(description = "공지사항 목록 조회 성공 응답", example = """
    {
        "success": true,
        "message": "공지 목록 조회를 성공했습니다.",
        "data": {
            "notices": [
                {
                    "id": 1,
                    "title": "2학기 기말고사 안내",
                    "author": "김교사",
                    "attachedFiles": [
                        {
                            "id": 1,
                            "title": "기말고사_시간표.pdf",
                            "url": "https://example.com/files/1"
                        }
                    ],
                    "createdAt": "2023-12-01T09:00:00Z"
                },
                {
                    "id": 2,
                    "title": "겨울방학 안내",
                    "author": "이교사",
                    "attachedFiles": [],
                    "createdAt": "2023-12-05T10:30:00Z"
                }
            ]
        }
    }
""")
public class GetAllNoticesResponseDoc extends SuccessResponseDoc {

    @Schema(description = "공지사항 목록 정보")
    public GetAllNoticesDto.Response data;

    public GetAllNoticesResponseDoc() {
        this.message = "공지 목록 조회를 성공했습니다.";
        this.success = true;
        
        GetAllNoticesDto.NoticeResponse notice1 = GetAllNoticesDto.NoticeResponse.builder()
                .id(1L)
                .title("2학기 기말고사 안내")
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
                
        GetAllNoticesDto.NoticeResponse notice2 = GetAllNoticesDto.NoticeResponse.builder()
                .id(2L)
                .title("겨울방학 안내")
                .author("이교사")
                .attachedFiles(List.of())
                .createdAt(Instant.parse("2023-12-05T10:30:00Z"))
                .build();
                
        this.data = new GetAllNoticesDto.Response(List.of(notice1, notice2));
    }
}