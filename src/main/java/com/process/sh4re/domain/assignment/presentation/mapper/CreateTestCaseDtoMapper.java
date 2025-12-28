package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.CreateTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.CreateTestCaseDto;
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
