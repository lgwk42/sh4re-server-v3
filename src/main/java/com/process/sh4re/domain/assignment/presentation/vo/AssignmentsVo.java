package com.process.sh4re.domain.assignment.presentation.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

@Builder
public record AssignmentsVo(
        @NotNull(message = "과제들을 비워둘 수 없습니다.")
        List<AssignmentVo> assignments
) {
}
