package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class DeleteSubjectData {
    @Builder
    public record Command(
            Long subjectId
    ) {
        public static Command from(Long subjectId) {
            return Command.builder()
                    .subjectId(subjectId)
                    .build();
        }
    }

    @Builder
    public record Result(
            Long id
    ) {
    }
}
