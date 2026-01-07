package com.process.sh4re.domain.code.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(description = "코드 수정 요청 정보", example = """
    {
        "title": "웹기 수행평가 프로젝트 (수정)",
        "language": "JavaScript",
        "description": "지역 노인을 위한 서비스 (업데이트)",
        "code": "const app = () => { ... }"
    }
""")
public class UpdateCodeRequestDoc {
    @Schema(description = "제목")
    private String title;

    @Schema(description = "언어")
    private String language;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "코드")
    private String code;
}
