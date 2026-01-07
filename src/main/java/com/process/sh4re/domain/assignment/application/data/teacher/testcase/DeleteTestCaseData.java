package com.process.sh4re.domain.assignment.application.data.teacher.testcase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class DeleteTestCaseData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            Long assignmentId,
            Long testcaseId
    ) {
    }
}
