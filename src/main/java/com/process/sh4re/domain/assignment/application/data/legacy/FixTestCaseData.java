package com.process.sh4re.domain.assignment.application.data.legacy;

import lombok.Builder;

public class FixTestCaseData {
    @Builder
    public record Result(
            String input,
            String output,
            Boolean isPublic
    ) {
    }
}
