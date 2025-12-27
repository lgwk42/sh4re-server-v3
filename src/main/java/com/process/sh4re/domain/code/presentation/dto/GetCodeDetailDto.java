package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodeDetailDto {

    @Builder
    public record Response(
            Long id,
            String title,
            String description,
            String code,
            @JsonProperty("like_count")
            Integer likeCount,
            @JsonProperty("is_liked")
            Boolean isLiked,
            AuthorDto author,
            String language,
            @JsonProperty("created_at")
            String createdAt,
            SubjectDto subject,
            List<CommentDto> comments
    ) {
    }

    @Builder
    public record AuthorDto(
            String name,
            @JsonProperty("profile_url")
            String profileUrl
    ) {
    }

    @Builder
    public record SubjectDto(
            Long id,
            String name
    ) {
    }

    @Builder
    public record CommentDto(
            Long id,
            String content,
            CommentAuthorDto author,
            @JsonProperty("created_at")
            LocalDateTime createdAt,
            @JsonProperty("updated_at")
            LocalDateTime updatedAt
    ) {
    }

    @Builder
    public record CommentAuthorDto(
            Long id,
            String name,
            @JsonProperty("profile_url")
            String profileUrl
    ) {
    }
}
