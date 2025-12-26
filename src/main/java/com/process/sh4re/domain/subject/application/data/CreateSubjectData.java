package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class CreateSubjectData {

    @Builder
    public record CreateSubjectCommand(
            String name,
            String description,
            Integer year,
            Integer grade
    ) {}

    @Builder
    public record CreateSubjectResult(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade
    ) {}
}
