package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.CreateTestCaseDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "테스트케이스 생성 성공 응답", example = """
    {
        "success": true,
        "message": "테스트케이스가 성공적으로 생성되었습니다.",
        "data": {
            "id": 1,
            "input": "1 2",
            "output": "3",
            "is_public": true
        }
    }
""")
public class CreateTestCaseResponseDoc extends SuccessResponseDoc {

    @Schema(description = "생성된 테스트케이스 정보")
    public CreateTestCaseDto.Response data;
}
