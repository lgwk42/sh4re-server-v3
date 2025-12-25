package com.process.sh4re.domain.assignment.application.data;

import lombok.Builder;

public class CreateTestCaseData {
    @Builder
    public record Result(
            String input,
            String output,
            Boolean isPublic
    ) {
    }
}
