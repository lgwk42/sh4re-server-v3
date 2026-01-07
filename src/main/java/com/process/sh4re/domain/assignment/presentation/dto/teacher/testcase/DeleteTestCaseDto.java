package com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

public class DeleteTestCaseDto {
    @Builder
    public record Response(
            @JsonProperty("assignment_id")
            Long assignmentId,
            @JsonProperty("testcase_id")
            Long testcaseId
    ) {
    }
}
