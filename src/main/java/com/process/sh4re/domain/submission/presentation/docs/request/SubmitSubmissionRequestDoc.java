package com.process.sh4re.domain.submission.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "과제 제출 요청", example = """
    {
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
        "code_pieces": {
            "code_pieces": [
                {
                    "title": "solution",
                    "content": "print('hello')",
                    "language": "Python"
                }
            ]
        },
        "attached_files": {
            "attached_files": [
                {
                    "id": 1,
                    "title": "output",
                    "url": "https://files.example.com/output.txt"
                }
            ]
        }
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class SubmitSubmissionRequestDoc {
    @Schema(description = "코드 파일 묶음")
    private Object code_pile;

    @Schema(description = "코드 조각 목록")
    private Object code_pieces;

    @Schema(description = "첨부 파일 목록")
    private Object attached_files;
}
