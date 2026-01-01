package com.process.sh4re.domain.handout.presentation.dto;

import com.process.sh4re.domain.handout.vo.AttachedFileVo;
import com.process.sh4re.domain.handout.vo.SubjectVo;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

public class GetHandoutDetailDto {
    @Builder
    public record Response(
            Long id,
            String title,
            String description,
            List<AttachedFileVo> attachedFiles,
            Long authorId,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            SubjectVo subject
    ) {}
}
