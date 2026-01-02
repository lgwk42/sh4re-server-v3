package com.process.sh4re.domain.code.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.code.vo.AuthorVo;
import com.process.sh4re.domain.code.vo.CommentVo;
import com.process.sh4re.domain.code.vo.SubjectVo;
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
            AuthorVo author,
            String language,
            @JsonProperty("created_at")
            LocalDateTime createdAt,
            SubjectVo subject,
            List<CommentVo> comments
    ) {
    }
}
