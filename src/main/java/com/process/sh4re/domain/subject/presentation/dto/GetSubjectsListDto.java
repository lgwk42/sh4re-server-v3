package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

public class GetSubjectsListDto {

    @Builder
    public record Response(
            List<SubjectDto> data
    ) {
    }

    @Builder
    public record SubjectDto(
            Long id,
            String name,
            String description,
            Integer year,
            Integer grade,
            @JsonProperty("created_at")
            String createdAt,
            AuthorDto author
    ) {
    }

    @Builder
    public record AuthorDto(
            String name,
            @JsonProperty("profile_url")
            String profileUrl
    ) {
    }
}
