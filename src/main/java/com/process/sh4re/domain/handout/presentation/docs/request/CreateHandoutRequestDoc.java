package com.process.sh4re.domain.handout.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "수업자료 생성 요청", example = """
    {
        "title": "수업자료 1",
        "description": "수업자료 설명",
        "subjectId": 2,
        "attachedFiles": [
            { "id": 10 }
        ]
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateHandoutRequestDoc {
    @Schema(description = "제목")
    private String title;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "과목 ID")
    private Long subjectId;

    @Schema(description = "첨부 파일 목록")
    private Object attachedFiles;
}
