package com.process.sh4re.domain.user.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "테마 변경 요청", example = """
    {
        "theme": "LIGHT"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class ChangeThemeRequestDoc {
    @Schema(description = "테마 (LIGHT, DARK)")
    private String theme;
}
