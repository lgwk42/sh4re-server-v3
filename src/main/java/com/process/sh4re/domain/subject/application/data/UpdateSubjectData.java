package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class UpdateSubjectData {

    @Builder
    public record UpdateSubjectCommand(
            Long subjectId,
            String name,
            String description,
            Integer year,
            Integer grade
    ) {}

    @Builder
    public record UpdateSubjectResult(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade
    ) {}
}
