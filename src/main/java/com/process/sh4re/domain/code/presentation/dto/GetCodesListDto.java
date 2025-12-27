package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.code.application.data.GetCodesListData;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetCodesListDto {

    public record Request(
            @JsonProperty("subject_id")
            Long subjectId,
            @JsonProperty("author_id")
            Long authorId,
            String sort
    ) {
        public GetCodesListData.GetCodesListCommand toCommand() {
            return GetCodesListData.GetCodesListCommand.builder()
                    .subjectId(subjectId)
                    .authorId(authorId)
                    .sort(sort)
                    .build();
        }
    }

    @Builder
    public record Response(
            List<CodeDto> codes
    ) {
    }

    @Builder
    public record CodeDto(
            Long id,
            String title,
            String description,
            AuthorDto author,
            String language,
            String code,
            @JsonProperty("like_count")
            Integer likeCount,
            SubjectDto subject,
            @JsonProperty("created_at")
            String createdAt,
            @JsonProperty("updated_at")
            LocalDateTime updatedAt
    ) {
    }

    @Builder
    public record AuthorDto(
            Long id,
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
}
