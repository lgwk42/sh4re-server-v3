package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.CreateAssignmentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 생성 성공 응답", example = """
    {
        "success": true,
        "message": "과제 생성을 성공했습니다.",
        "data": {
            "id": 3,
            "subject_id": 1,
            "title": "정렬 알고리즘 과제",
            "description": "버블 정렬을 구현하세요.",
            "input_description": "정수 배열",
            "output_description": "정렬된 배열",
            "attached_files": {
                "attached_files": [
                    {
                        "id": 10,
                        "title": "sample",
                        "url": "https://files.example.com/sample.zip"
                    }
                ]
            },
            "test_cases": {
                "test_cases": [
                    {
                        "id": 1,
                        "input": "3 2 1",
                        "output": "1 2 3",
                        "is_public": true
                    }
                ]
            },
            "deadline": "2026-01-07T12:00:00",
            "unit_id": 2
        }
    }
""")
public class CreateAssignmentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "생성된 과제 정보")
    public CreateAssignmentDto.Response data;
}
