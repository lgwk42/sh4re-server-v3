package com.process.sh4re.domain.submission.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.submission.presentation.dto.FindSubmissionDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 제출 조회 성공 응답", example = """
    {
        "success": true,
        "message": "과제를 성공적으로 조회했습니다.",
        "data": {
            "my_submission": {
                "codePileVo": {
                    "files": {
                        "files": [
                            {
                                "file_name": "main.py",
                                "file_content": "print('hello')"
                            }
                        ]
                    },
                    "folders": {
                        "folders": []
                    }
                },
                "codePieces": {
                    "code_pieces": []
                },
                "attachedFiles": {
                    "attached_files": []
                }
            }
        }
    }
""")
public class FindSubmissionResponseDoc extends SuccessResponseDoc {

    @Schema(description = "제출 조회 결과")
    public FindSubmissionDto.Response data;
}
