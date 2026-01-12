package com.process.sh4re.domain.assignment.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "테스트케이스 수정 요청", example = """
    {
        "input": "2 3",
        "output": "5",
        "is_public": false
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class FixTestCaseRequestDoc {
    @Schema(description = "입력값")
    private String input;

    @Schema(description = "출력값")
    private String output;

    @Schema(description = "공개 여부")
    private Boolean is_public;
}
