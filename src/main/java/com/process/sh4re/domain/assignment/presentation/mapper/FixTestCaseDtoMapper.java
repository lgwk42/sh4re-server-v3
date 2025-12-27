package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FixTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.FixTestCaseDto;

public class FixTestCaseDtoMapper {
    public static FixTestCaseDto.Response toResponse(FixTestCaseData.Result result) {
        return FixTestCaseDto.Response.builder()
                .input(result.input())
                .output(result.output())
                .isPublic(result.isPublic())
                .build();
    }
}
