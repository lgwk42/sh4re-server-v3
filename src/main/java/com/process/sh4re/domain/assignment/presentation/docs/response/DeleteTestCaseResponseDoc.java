package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.DeleteTestCaseDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "테스트케이스 삭제 성공 응답", example = """
    {
        "success": true,
        "message": "테스트케이스가 성공적으로 삭제되었습니다.",
        "data": {
            "assignment_id": 3,
            "testcase_id": 7
        }
    }
""")
public class DeleteTestCaseResponseDoc extends SuccessResponseDoc {

    @Schema(description = "삭제된 테스트케이스 정보")
    public DeleteTestCaseDto.Response data;
}
