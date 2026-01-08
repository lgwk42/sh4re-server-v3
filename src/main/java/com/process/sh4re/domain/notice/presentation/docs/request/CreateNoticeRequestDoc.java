package com.process.sh4re.domain.notice.presentation.docs.request;

import com.process.sh4re.domain.notice.vo.NotAttachedFileVo;
import com.process.sh4re.domain.notice.vo.NoticeTargetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Schema(description = "공지사항 등록 요청 정보", example = """
    {
        "label": "중요",
        "title": "2학기 기말고사 안내",
        "content": "2학기 기말고사 일정을 안내합니다.",
        "subjectId": 1,
        "targets": [
            {
                "class_number": 1
            },
            {
                "class_number": 2
            }
        ],
        "attachedFiles": [
            {
                "id": 1
            }
        ]
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateNoticeRequestDoc {
    @Schema(description = "공지사항 라벨")
    private String label;

    @Schema(description = "공지사항 제목")
    private String title;

    @Schema(description = "공지사항 내용")
    private String content;

    @Schema(description = "과목 ID")
    private Long subjectId;

    @Schema(description = "공지사항 대상 클래스 목록")
    private List<NoticeTargetVo> targets;

    @Schema(description = "첨부 파일 목록")
    private List<NotAttachedFileVo> attachedFiles;
}