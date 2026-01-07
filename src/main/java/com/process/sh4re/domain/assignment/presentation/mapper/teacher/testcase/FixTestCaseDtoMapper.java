package com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.FixTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.FixTestCaseDto;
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
