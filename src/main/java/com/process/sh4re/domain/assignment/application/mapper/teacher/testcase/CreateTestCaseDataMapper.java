package com.process.sh4re.domain.assignment.application.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import org.springframework.stereotype.Component;

@Component
public class CreateTestCaseDataMapper {
    public static CreateTestCaseData.Result toResult(Assignment assignment, TestCase testCase) {
        return CreateTestCaseData.Result.builder()
                .id(assignment.getId())
                .input(testCase.getInput())
                .output(testCase.getOutput())
                .isPublic(testCase.getIsPublic())
                .build();
    }
}
