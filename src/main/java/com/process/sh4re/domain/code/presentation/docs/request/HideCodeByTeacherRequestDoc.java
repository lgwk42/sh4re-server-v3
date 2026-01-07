package com.process.sh4re.domain.code.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "코드 숨김 요청 정보", example = """
    {
        "is_hidden": true
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class HideCodeByTeacherRequestDoc {
    @Schema(description = "숨김 여부", example = "true")
    private Boolean is_hidden;
}
