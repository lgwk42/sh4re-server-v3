package com.process.sh4re.domain.user.presentation.docs.response;

import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.GetUserProfileDto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "사용자 프로필 조회 성공 응답", example = """
    {
        "success": true,
        "message": "사용자 프로필 조회를 성공했습니다.",
        "data": {
            "id": 2,
            "username": "student01",
            "email": "student01@example.com",
            "name": "김철수",
            "grade": 2,
            "classNumber": 1,
            "studentNumber": 12,
            "role": "STUDENT",
            "school": {
                "id": 1,
                "name": "프로세스고",
                "code": "PROC01"
            },
            "createdAt": "2026-01-07T12:34:56"
        }
    }
""")
public class GetUserProfileResponseDoc extends SuccessResponseDoc {

    @Schema(description = "사용자 프로필")
    public GetUserProfileDto.Response data;
}
