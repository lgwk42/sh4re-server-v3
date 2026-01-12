package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.student.FindAssignmentDetailedDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "과제 상세 조회 성공 응답", example = """
    {
        "success": true,
        "message": "과제 조회를 성공했습니다.",
        "data": {
            "id": 3,
            "subject_id": 1,
            "unit_id": 2,
            "title": "퀵 정렬",
            "description": "퀵 정렬 구현",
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
            },
            "deadline": "2026-01-20T23:59:59",
            "status": "ONGOING",
            "author_name": "홍길동",
            "attached_files": {
                "attached_files": [
                    {
                        "id": 11,
                        "title": "guide",
                        "url": "https://files.example.com/guide.pdf"
                    }
                ]
            }
        }
    }
""")
public class FindAssignmentDetailedResponseDoc extends SuccessResponseDoc {

    @Schema(description = "과제 상세 정보")
    public FindAssignmentDetailedDto.Response data;
}
