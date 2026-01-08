package com.process.sh4re.domain.assignment.application.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.FixTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import org.springframework.stereotype.Component;

@Component
public class FixTestCaseDataMapper {
    public static FixTestCaseData.Result toResult(TestCase testCase) {
        return FixTestCaseData.Result.builder()
                .id(testCase.getAssignment().getId())
                .input(testCase.getInput())
                .output(testCase.getOutput())
                .isPublic(testCase.getIsPublic())
                .build();
    }
}
