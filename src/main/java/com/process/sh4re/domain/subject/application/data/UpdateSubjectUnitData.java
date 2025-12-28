package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class UpdateSubjectUnitData {
    @Builder
    public record Command(
            String title,
            String description,
            Integer orderIndex
    ) {
    }

    @Builder
    public record Result(
            String title,
            String description,
            Integer orderIndex
    ) {
    }
}
