package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FixTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FixTestCaseDto;
import org.springframework.stereotype.Component;

@Component
public class FixTestCaseDtoMapper {
    public static FixTestCaseDto.Response toResponse(FixTestCaseData.Result result) {
        return FixTestCaseDto.Response.builder()
                .input(result.input())
                .output(result.output())
                .isPublic(result.isPublic())
                .build();
    }
}
