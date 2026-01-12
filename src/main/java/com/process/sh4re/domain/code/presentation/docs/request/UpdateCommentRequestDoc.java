package com.process.sh4re.domain.code.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "댓글 수정 요청 정보", example = """
    {
        "content": "수정된 댓글입니다."
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCommentRequestDoc {
    @Schema(description = "댓글 내용", example = "수정된 댓글입니다.")
    private String content;
}
