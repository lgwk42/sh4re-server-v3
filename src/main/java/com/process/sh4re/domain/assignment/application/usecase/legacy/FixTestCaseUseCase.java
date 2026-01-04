package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.FixTestCaseData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixTestCaseUseCase {
    private final AssignmentRepository assignmentRepository;

    // 테스트 케이스 수정
    public FixTestCaseData.Result fixTestCase(Long assignmentId, Long testcaseId) {
        return FixTestCaseData.Result.builder().build();
    }
}
