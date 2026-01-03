package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TestCasesVoResponseMapper {
    public static TestCasesVo.Response toResponse(List<TestCase> testCases) {
        List<TestCasesVo.TestCase> cases = testCases.stream()
                .map(tc -> TestCasesVo.TestCase.builder()
                        .id(tc.getId())
                        .input(tc.getInput())
                        .output(tc.getOutput())
                        .isPublic(tc.getIsPublic())
                        .build())
                .toList();

        return TestCasesVo.Response.builder()
                .testCases(cases)
                .build();
    }
}
