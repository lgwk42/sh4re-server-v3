package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record ClassVo(
        @JsonProperty("class_number")
        @NotNull(message = "반 번호는 필수입니다.")
        Integer classNumber,
        @JsonProperty("performance_rate")
        @NotNull(message = "수행 비율은 필수입니다.")
        Double performanceRate
) {
}
