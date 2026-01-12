package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.GetMyProfileDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "본인 프로필 조회 성공 응답", example = """
    {
        "success": true,
        "message": "본인 조회를 성공했습니다.",
        "data": {
            "id": 1,
            "username": "teacher01",
            "email": "teacher01@example.com",
            "name": "홍길동",
            "grade": 2,
            "classNumber": 1,
            "studentNumber": 12,
            "role": "TEACHER",
            "theme": "LIGHT",
            "school": {
                "id": 1,
                "name": "프로세스고",
                "code": "PROC01"
            },
            "createdAt": "2026-01-07T12:34:56"
        }
    }
""")
public class GetMyProfileResponseDoc extends SuccessResponseDoc {

    @Schema(description = "본인 프로필")
    public GetMyProfileDto.Response data;
}
