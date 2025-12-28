package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.Date;

@Builder
public record AssignmentVo(
        @NotNull(message = "과제 ID는 필수입니다.")
        Long id,
        @NotBlank(message = "과제 제목은 필수입니다.")
        String title,
        @NotNull(message = "단원 정보는 필수입니다.")
        UnitVo unit,
        @NotNull(message = "마감일은 필수입니다.")
        Date deadline,
        @JsonProperty("performance_rate")
        @NotNull(message = "수행률은 필수입니다.")
        Double performanceRate
) {
}
