package com.process.sh4re.domain.assignment.presentation.docs.response;

import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindStudentAssignmentDto;
import com.process.sh4re.domain.common.docs.response.SuccessResponseDoc;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "특정 학생 과제 제출물 조회 성공 응답", example = """
    {
        "success": true,
        "message": "특정 학생의 과제 제출물을 성공적으로 조회했습니다.",
        "data": {
            "code_pile": {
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
            "attached_files": {
                "attached_files": [
                    {
                        "id": 1,
                        "title": "result",
                        "url": "https://files.example.com/result.txt"
                    }
                ]
            }
        }
    }
""")
public class DashboardStudentAssignmentResponseDoc extends SuccessResponseDoc {

    @Schema(description = "학생 과제 제출물")
    public FindStudentAssignmentDto.Response data;
}
