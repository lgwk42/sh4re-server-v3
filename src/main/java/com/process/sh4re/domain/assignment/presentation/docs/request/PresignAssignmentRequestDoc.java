package com.process.sh4re.domain.assignment.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "과제 첨부 파일 업로드 URL 발급 요청", example = """
    {
        "title": "과제 참고자료",
        "filename": "assignment-guide.pdf",
        "content_type": "application/pdf",
        "size": 204800
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class PresignAssignmentRequestDoc {
    @Schema(description = "파일 제목")
    private String title;

    @Schema(description = "파일 이름")
    private String filename;

    @Schema(description = "파일 Content-Type")
    private String content_type;

    @Schema(description = "파일 크기")
    private Long size;
}
