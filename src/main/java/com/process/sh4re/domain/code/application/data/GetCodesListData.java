package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodesListData {

    @Builder
    public record GetCodesListCommand(
            Long subjectId,
            Long authorId,
            String sort
    ) {
    }

    @Builder
    public record GetCodesListResult(
            List<CodeResult> codes
    ) {
    }

    @Builder
    public record CodeResult(
            Long id,
            String title,
            String description,
            AuthorResult author,
            String language,
            String code,
            Integer likeCount,
            SubjectResult subject,
            String createdAt,
            LocalDateTime updatedAt
    ) {
    }

    @Builder
    public record AuthorResult(
            Long id,
            String name,
            String profileUrl
    ) {
    }

    @Builder
    public record SubjectResult(
            Long id,
            String name
    ) {
    }
}
