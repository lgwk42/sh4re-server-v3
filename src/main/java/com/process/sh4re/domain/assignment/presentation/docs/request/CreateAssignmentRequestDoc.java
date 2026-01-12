package com.process.sh4re.domain.assignment.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "과제 생성 요청", example = """
    {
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
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateAssignmentRequestDoc {
    @Schema(description = "과목 ID")
    private Long subject_id;

    @Schema(description = "과제 제목")
    private String title;

    @Schema(description = "과제 설명")
    private String description;

    @Schema(description = "입력 설명")
    private String input_description;

    @Schema(description = "출력 설명")
    private String output_description;

    @Schema(description = "첨부 파일 목록")
    private Object attached_files;

    @Schema(description = "테스트케이스 목록")
    private Object test_cases;

    @Schema(description = "마감일")
    private String deadline;

    @Schema(description = "단원 ID")
    private Long unit_id;
}
