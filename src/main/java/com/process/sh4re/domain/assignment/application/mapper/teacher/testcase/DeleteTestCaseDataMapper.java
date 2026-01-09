package com.process.sh4re.domain.assignment.application.mapper.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import org.springframework.stereotype.Component;

@Component
public class DeleteTestCaseDataMapper {
    public static DeleteTestCaseData.Result toResult(TestCase testCase) {
        return DeleteTestCaseData.Result.builder()
                .assignmentId(testCase.getAssignment().getId())
                .testcaseId(testCase.getId())
                .build();
    }
}
