package com.process.sh4re.domain.code.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record CodeVo(
    Long id,
    String title,
    String description,
    AuthorVo author,
    String language,
    String code,
    @JsonProperty("like_count")
    Integer likeCount,
    SubjectVo subject,
    @JsonProperty("created_at")
    String createdAt,
    @JsonProperty("updated_at")
    String updatedAt
) {}
