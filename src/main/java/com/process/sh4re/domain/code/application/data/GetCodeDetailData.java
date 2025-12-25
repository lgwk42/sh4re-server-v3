package com.process.sh4re.domain.code.application.data;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodeDetailData {

    @Builder
    public record GetCodeDetailCommand(
            Long codeId
    ) {
        public static GetCodeDetailCommand from(Long codeId) {
            return new GetCodeDetailCommand(codeId);
        }
    }

    @Builder
    public record GetCodeDetailResult(
            Long id,
            String title,
            String description,
            String code,
            Integer likeCount,
            Boolean isLiked,
            AuthorInfo author,
            String language,
            String createdAt,
            SubjectInfo subject,
            List<CommentInfo> comments
    ) {
    }

    @Builder
    public record AuthorInfo(
            String name,
            String profileUrl
    ) {
    }

    @Builder
    public record SubjectInfo(
            Long id,
            String name
    ) {
    }

    @Builder
    public record CommentInfo(
            Long id,
            String content,
            CommentAuthorInfo author,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
    }

    @Builder
    public record CommentAuthorInfo(
            Long id,
            String name,
            String profileUrl
    ) {
    }
}
