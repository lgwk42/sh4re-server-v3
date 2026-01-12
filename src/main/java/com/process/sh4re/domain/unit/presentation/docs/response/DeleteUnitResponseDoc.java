package com.process.sh4re.domain.unit.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "소단원 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "소단원 삭제를 성공했습니다."
    }
""")
public class DeleteUnitResponseDoc extends SuccessResponseDoc {
}
