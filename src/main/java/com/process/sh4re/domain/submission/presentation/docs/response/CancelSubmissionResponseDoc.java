package com.process.sh4re.domain.submission.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.submission.presentation.dto.CancelSubmissionDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 제출 취소 성공 응답", example = """
    {
        "success": true,
        "message": "과제를 성공적으로 제출 취소했습니다.",
        "data": {
            "id": 3
        }
    }
""")
public class CancelSubmissionResponseDoc extends SuccessResponseDoc {

    @Schema(description = "제출 취소 결과")
    public CancelSubmissionDto.Response data;
}
