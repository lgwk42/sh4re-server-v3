package com.process.sh4re.domain.assignment.application.usecase.teacher;

import com.process.sh4re.domain.assignment.application.data.teacher.FixTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.notfound.TestCaseNotFoundException;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixTestCaseForStudentUseCase {
    private final TestCaseRepository testCaseRepository;
    private final CheckTeacherPolicy checkTeacherPolicy;

    // 테스트 케이스 수정
    public FixTestCaseData.Result execute(FixTestCaseData.Command command) {
        checkTeacherPolicy.check(command.actor());

        TestCase testCase = testCaseRepository.findById(command.id())
                .orElseThrow(TestCaseNotFoundException::new);

        testCase.setInput(command.input());
        testCase.setOutput(command.output());
        testCase.setIsPublic(command.isPublic());

        testCaseRepository.save(testCase);

        return FixTestCaseData.Result.builder()
                .id(testCase.getAssignment().getId())
                .input(testCase.getInput())
                .output(testCase.getOutput())
                .isPublic(testCase.getIsPublic())
                .build();
    }
}
