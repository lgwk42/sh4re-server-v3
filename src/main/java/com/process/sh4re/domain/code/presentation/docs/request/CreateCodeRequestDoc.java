package com.process.sh4re.domain.code.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "코드 등록 요청 정보", example = """
    {
        "subject_id": 1,
        "title": "웹기 수행평가 프로젝트",
        "language": "HTML",
        "description": "지역 노인을 위한 서비스",
        "code": "<html>...</html>"
    }
""")
@AllArgsConstructor
@NoArgsConstructor

public class CreateCodeRequestDoc {
    @Schema(description = "과목 ID")
    private Long subject_id;

    @Schema(description = "제목")
    private String title;

    @Schema(description = "언어")
    private String language;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "코드")
    private String code;
}
