package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.DeleteTestCaseDto;
import org.springframework.stereotype.Component;

@Component
public class DeleteTestCaseDtoMapper {
    public static DeleteTestCaseDto.Response toResponse(DeleteTestCaseData.Result result) {
        return DeleteTestCaseDto.Response.builder()
                .assignmentId(result.assignmentId())
                .testcaseId(result.testcaseId())
                .build();
    }
}
