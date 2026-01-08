package com.process.sh4re.domain.assignment.application.usecase.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.DeleteTestCaseData;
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
public class DeleteTestCaseForTeacherUseCase {
    private final ModifyTestCasePolicy modifyTestCasePolicy;
    private final TestCaseRepository testCaseRepository;

    // 테스트 케이스 삭제
    public DeleteTestCaseData.Result execute(DeleteTestCaseData.Command command) {
        modifyTestCasePolicy.check(command.actor(), command.id());

        TestCase testCase = testCaseRepository.findById(command.id())
                        .orElseThrow(TestCaseNotFoundException::new);

        testCaseRepository.deleteById(command.id());

        return DeleteTestCaseData.Result.builder()
                .assignmentId(testCase.getAssignment().getId())
                .testcaseId(testCase.getId())
                .build();
    }
}
