package com.process.sh4re.domain.unit.application.data;

import lombok.Builder;

public class CreateUnitData {
    @Builder
    public record Command(
            String title,
            String description,
            Integer orderIndex
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title
    ) {
    }
}
