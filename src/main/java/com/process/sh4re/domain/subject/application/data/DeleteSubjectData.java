package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

public class DeleteSubjectData {

    @Builder
    public record DeleteSubjectCommand(
            Long subjectId
    ) {
        public static DeleteSubjectCommand from(Long subjectId) {
            return DeleteSubjectCommand.builder()
                    .subjectId(subjectId)
                    .build();
        }
    }

    @Builder
    public record DeleteSubjectResult(
            Long id
    ) {}
}
