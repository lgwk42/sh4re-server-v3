package com.process.sh4re.domain.assignment.application.usecase.teacher.testcase;

import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.assignment.domain.entity.TestCase;
import com.process.sh4re.domain.assignment.exception.notfound.AssignmentNotFoundException;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.assignment.repository.TestCaseRepository;
import com.process.sh4re.domain.common.policy.CheckTeacherPolicy;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Transactional
public class CreateTestCaseForTeacherUseCase {
    private final AssignmentRepository assignmentRepository;
    private final TestCaseRepository testCaseRepository;
    private final CheckTeacherPolicy checkTeacherPolicy;

    // 테스트 케이스 생성
    public CreateTestCaseData.Result execute(CreateTestCaseData.Command command) {
        checkTeacherPolicy.check(command.actor());

        Assignment assignment = assignmentRepository.findById(command.id())
                .orElseThrow(AssignmentNotFoundException::new);

        TestCase testCase = TestCase.builder()
                .input(command.input())
                .output(command.output())
                .isPublic(command.isPublic())
                .assignment(assignment)
                .build();

        testCaseRepository.save(testCase);

        return CreateTestCaseData.Result.builder()
                .id(assignment.getId())
                .input(testCase.getInput())
                .output(testCase.getOutput())
                .isPublic(testCase.getIsPublic())
                .build();
    }
}
