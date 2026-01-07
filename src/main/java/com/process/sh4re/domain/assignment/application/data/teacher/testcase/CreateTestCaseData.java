package com.process.sh4re.domain.assignment.application.data.teacher.testcase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class CreateTestCaseData {
    @Builder
    public record Command(
            String input,
            String output,
            Boolean isPublic,
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String input,
            String output,
            Boolean isPublic
    ) {
    }
}
