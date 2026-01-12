package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.FixTestCaseDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "테스트케이스 수정 성공 응답", example = """
    {
        "success": true,
        "message": "테스트케이스가 성공적으로 수정되었습니다.",
        "data": {
            "input": "2 3",
            "output": "5",
            "is_public": false
        }
    }
""")
public class FixTestCaseResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 테스트케이스 정보")
    public FixTestCaseDto.Response data;
}
