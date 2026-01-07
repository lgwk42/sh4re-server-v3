package com.process.sh4re.domain.code.presentation.docs.response;

import com.process.sh4re.domain.code.presentation.dto.GetCodesListDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "코드 목록 조회 성공 응답", example = """
    {
        "success": true,
        "message": "코드 목록 조회를 성공했습니다.",
        "data": {
            "codes": [
                {
                    "id": 1,
                    "title": "웹기 수행평가 프로젝트",
                    "description": "지역 노인을 위한 서비스",
                    "author": {
                        "id": 1,
                        "name": "김철수"
                    },
                    "language": "HTML",
                    "code": "<html>...</html>",
                    "like_count": 5,
                    "subject": {
                        "id": 2,
                        "name": "웹 프로그래밍"
                    },
                    "created_at": "2026-01-07T12:34:56",
                    "updated_at": "2026-01-07T12:34:56"
                },
                {
                    "id": 2,
                    "title": "Python 알고리즘",
                    "description": "정렬 알고리즘 구현",
                    "author": {
                        "id": 2,
                        "name": "이영희"
                    },
                    "language": "Python",
                    "code": "def sort()...",
                    "like_count": 3,
                    "subject": {
                        "id": 2,
                        "name": "웹 프로그래밍"
                    },
                    "created_at": "2026-01-07T12:30:00",
                    "updated_at": "2026-01-07T12:30:00"
                }
            ],
            "has_next": false,
            "last_id": 2
        }
    }
""")
public class GetCodesListResponseDoc extends SuccessResponseDoc {

    @Schema(description = "코드 목록")
    public GetCodesListDto.Response data;

}
