package com.process.sh4re.domain.code.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "댓글 등록 요청 정보", example = """
    {
        "code_id": 1,
        "content": "좋은 코드네요!"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateCommentRequestDoc {
    @Schema(description = "코드 ID", example = "1")
    private Long code_id;

    @Schema(description = "댓글 내용", example = "좋은 코드네요!")
    private String content;
}
