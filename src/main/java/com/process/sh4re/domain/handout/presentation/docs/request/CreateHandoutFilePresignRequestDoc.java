package com.process.sh4re.domain.handout.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "수업자료 첨부 파일 업로드 URL 발급 요청", example = """
    {
        "filename": "guide.pdf",
        "contentType": "application/pdf",
        "size": 204800
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateHandoutFilePresignRequestDoc {
    @Schema(description = "파일 이름")
    private String filename;

    @Schema(description = "파일 Content-Type")
    private String contentType;

    @Schema(description = "파일 크기")
    private Long size;
}
