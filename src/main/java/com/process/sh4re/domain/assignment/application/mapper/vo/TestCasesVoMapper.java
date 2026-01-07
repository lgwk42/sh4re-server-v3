package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TestCasesVoMapper {
    public static TestCasesVo.Vo toVo(List<TestCase> testCases) {
        if (testCases == null) return null;

        return TestCasesVo.Vo.builder()
                .testCases(
                        testCases.stream()
                                .map(TestCasesVoMapper::toTestCaseVo)
                                .toList()
                )
                .build();
    }

    private static TestCasesVo.TestCase toTestCaseVo(TestCase testCase) {
        if (testCase == null) return null;

        return TestCasesVo.TestCase.builder()
                .id(testCase.getId())
                .input(testCase.getInput())
                .output(testCase.getOutput())
                .isPublic(testCase.getIsPublic())
                .build();
    }
}
