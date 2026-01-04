package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

public class DeleteTestCaseData {
    @Builder
    public record Result(
            Long assignmentId,
            Long testcaseId
    ) {
    }
}
