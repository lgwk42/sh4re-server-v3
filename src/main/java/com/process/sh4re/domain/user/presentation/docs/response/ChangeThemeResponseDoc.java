package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "테마 변경 성공 응답", example = """
    {
        "success": true,
        "message": "테마 변경을 성공했습니다.",
        "data": {
            "theme": "LIGHT"
        }
    }
""")
public class ChangeThemeResponseDoc extends SuccessResponseDoc {

    @Schema(description = "변경된 테마 정보")
    public ChangeThemeDto.Response data;
}
