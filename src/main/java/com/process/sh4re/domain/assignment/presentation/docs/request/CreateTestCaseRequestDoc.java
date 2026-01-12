package com.process.sh4re.domain.assignment.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "테스트케이스 생성 요청", example = """
    {
        "input": "1 2",
        "output": "3",
        "is_public": true
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class CreateTestCaseRequestDoc {
    @Schema(description = "입력값")
    private String input;

    @Schema(description = "출력값")
    private String output;

    @Schema(description = "공개 여부")
    private Boolean is_public;
}
