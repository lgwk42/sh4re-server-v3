package com.process.sh4re.domain.subject.application.data;

import lombok.Builder;

import java.util.List;

public class GetSubjectsListData {

    @Builder
    public record GetSubjectsListCommand() {
    }

    @Builder
    public record GetSubjectsListResult(
            List<SubjectResult> subjects
    ) {
    }

    @Builder
    public record SubjectResult(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade,
            String createdAt,
            AuthorResult author
    ) {
    }

    @Builder
    public record AuthorResult(
            String name,
            String profileUrl
    ) {
    }
}
