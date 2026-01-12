package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.FixAssignmentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 수정 성공 응답", example = """
    {
        "success": true,
        "message": "과제 정보 수정에 성공했습니다.",
        "data": {
            "id": 3,
            "subject_id": 1,
            "title": "정렬 알고리즘 과제 (수정)",
            "description": "퀵 정렬을 구현하세요.",
            "input_description": "정수 배열",
            "output_description": "정렬된 배열",
            "attached_files": {
                "attached_files": [
                    {
                        "id": 11,
                        "title": "guide",
                        "url": "https://files.example.com/guide.pdf"
                    }
                ]
            },
            "test_cases": {
                "test_cases": [
                    {
                        "id": 2,
                        "input": "5 1 4",
                        "output": "1 4 5",
                        "is_public": false
                    }
                ]
            },
            "deadline": "2026-01-10T12:00:00",
            "unit_id": 2
        }
    }
""")
public class FixAssignmentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "수정된 과제 정보")
    public FixAssignmentDto.Response data;
}
