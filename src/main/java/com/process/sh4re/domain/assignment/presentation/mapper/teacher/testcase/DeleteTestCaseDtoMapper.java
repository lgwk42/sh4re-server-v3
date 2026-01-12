package com.process.sh4re.domain.assignment.presentation.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.DeleteTestCaseDto;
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
