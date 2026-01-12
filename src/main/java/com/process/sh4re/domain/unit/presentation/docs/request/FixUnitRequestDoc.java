package com.process.sh4re.domain.unit.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "소단원 수정 요청", example = """
    {
        "title": "정렬 (수정)",
        "description": "정렬 알고리즘 개요",
        "order_index": 1
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class FixUnitRequestDoc {
    @Schema(description = "단원 제목")
    private String title;

    @Schema(description = "단원 설명")
    private String description;

    @Schema(description = "단원 순서")
    private Integer order_index;
}
