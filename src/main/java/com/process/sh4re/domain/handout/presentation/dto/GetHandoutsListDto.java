package com.process.sh4re.domain.handout.presentation.dto;

import com.process.sh4re.domain.handout.vo.HandoutVo;
import lombok.Builder;

import java.util.List;

public class GetHandoutsListDto {
    @Builder
    public record Response(
            List<HandoutVo> content,
            Integer page,
            Integer size,
            Long totalElements,
            Integer totalPages
    ) {}
}
