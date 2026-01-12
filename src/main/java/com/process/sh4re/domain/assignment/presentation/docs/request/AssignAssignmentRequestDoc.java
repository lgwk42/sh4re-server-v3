package com.process.sh4re.domain.assignment.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "그룹 과제 할당 요청", example = """
    {
        "deadline": "2026-01-20T23:59:59"
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class AssignAssignmentRequestDoc {
    @Schema(description = "마감일")
    private String deadline;
}
