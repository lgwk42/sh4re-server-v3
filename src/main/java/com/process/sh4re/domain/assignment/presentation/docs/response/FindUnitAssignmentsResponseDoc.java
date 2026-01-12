package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.student.FindUnitAssignmentsDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "단원별 과제 조회 성공 응답", example = """
    {
        "success": true,
        "message": "과제 조회를 성공했습니다.",
        "data": {
            "unit_assignments": [
                {
                    "unit_assignment": {
                        "unit_id": 1,
                        "unit_title": "정렬",
                        "order_index": 1,
                        "group_assignments": [
                            {
                                "id": 10,
                                "subject_id": 1,
                                "unit_id": 1,
                                "title": "버블 정렬",
                                "description": "기본 정렬",
                                "deadline": "2026-01-20T23:59:59",
                                "created_at": "2026-01-07T12:34:56"
                            }
                        ]
                    }
                }
            ]
        }
    }
""")
public class FindUnitAssignmentsResponseDoc extends SuccessResponseDoc {

    @Schema(description = "단원별 과제 목록")
    public FindUnitAssignmentsDto.Response data;
}
