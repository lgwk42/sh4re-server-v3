package com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.CreateTestCaseDto;
import org.springframework.stereotype.Component;

@Component
public class CreateTestCaseDtoMapper {
    public static CreateTestCaseDto.Response toResponse(CreateTestCaseData.Result result) {
        return CreateTestCaseDto.Response.builder()
                .id(result.id())
                .input(result.input())
                .output(result.output())
                .isPublic(result.isPublic())
                .build();
    }
}
