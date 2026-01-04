package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

public class CreateTestCaseData {
    @Builder
    public record Result(
            Long id,
            String input,
            String output,
            Boolean isPublic
    ) {
    }
}
