package com.process.sh4re.domain.unit.application.data;

import lombok.Builder;

public class FixUnitData {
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
            String description
    ) {
    }
}
