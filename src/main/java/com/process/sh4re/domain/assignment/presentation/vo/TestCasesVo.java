package com.process.sh4re.domain.assignment.presentation.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

@Builder
public record TestCasesVo(
        @JsonProperty("test_cases")
        @NotEmpty
        List<TestCaseVo> testCases
) {
}
