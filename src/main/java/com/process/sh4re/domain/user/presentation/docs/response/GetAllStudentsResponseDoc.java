package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.GetAllStudentsDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "학생 목록 조회 성공 응답", example = """
    {
        "success": true,
        "message": "학생 목록을 성공적으로 조회했습니다.",
        "data": {
            "students": [
                {
                    "id": 2,
                    "username": "student01",
                    "email": "student01@example.com",
                    "name": "김철수",
                    "grade": 2,
                    "classNumber": 1,
                    "studentNumber": 12
                }
            ]
        }
    }
""")
public class GetAllStudentsResponseDoc extends SuccessResponseDoc {

    @Schema(description = "학생 목록")
    public GetAllStudentsDto.Response data;
}
