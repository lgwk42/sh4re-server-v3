package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.CreateTestCaseData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateTestCaseUseCase {
    private final AssignmentRepository assignmentRepository;

    // 테스트 케이스 생성
    public CreateTestCaseData.Result createTestCase(Long id) {
        return CreateTestCaseData.Result.builder().build();
    }
}
