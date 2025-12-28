package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class CreateSubjectUnitData {
    @Builder
    public record Command(
            String title,
            String description
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title,
            Integer orderIndex
    ) {
    }
}
