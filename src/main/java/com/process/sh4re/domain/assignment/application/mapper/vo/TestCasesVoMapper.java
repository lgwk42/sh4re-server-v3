package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TestCasesVoMapper {
    public static TestCasesVo.Vo toVo(List<TestCase> testCases) {
        List<TestCasesVo.TestCase> cases = testCases.stream()
                .map(tc -> TestCasesVo.TestCase.builder()
                        .id(tc.getId())
                        .input(tc.getInput())
                        .output(tc.getOutput())
                        .isPublic(tc.getIsPublic())
                        .build())
                .toList();

        return TestCasesVo.Vo.builder()
                .testCases(cases)
                .build();
    }
}
