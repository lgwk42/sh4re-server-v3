package com.process.sh4re.domain.subject.presentation.dto;

import com.process.sh4re.domain.subject.vo.SubjectVo;
import lombok.Builder;

import java.util.List;

public class GetSubjectsListDto {
    @Builder
    public record Response(
            List<SubjectVo> subjects
    ) {
    }
}
