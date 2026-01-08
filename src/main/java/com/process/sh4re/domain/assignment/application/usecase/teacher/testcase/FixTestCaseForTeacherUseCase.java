package com.process.sh4re.domain.assignment.application.usecase.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.FixTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.notfound.TestCaseNotFoundException;
import com.process.sh4re.domain.assignment.policy.ModifyTestCasePolicy;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class FixTestCaseForTeacherUseCase {
    private final TestCaseRepository testCaseRepository;
    private final ModifyTestCasePolicy modifyTestCasePolicy;

    // 테스트 케이스 수정
    public FixTestCaseData.Result execute(FixTestCaseData.Command command) {
        modifyTestCasePolicy.check(command.actor(), command.id());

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
