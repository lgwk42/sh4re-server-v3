package com.process.sh4re.domain.handout.application.data;

import lombok.Builder;

public class DeleteHandoutData {

    @Builder
    public record Command(
            Long handoutId
    ) {
        public static Command from(Long handoutId) {
            return Command.builder()
                    .handoutId(handoutId)
                    .build();
        }
    }

    @Builder
    public record Result(
            Long id
    ) {}
}
