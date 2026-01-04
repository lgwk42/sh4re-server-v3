package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteTestCaseUseCase {
    private final AssignmentRepository assignmentRepository;

    // 테스트 케이스 삭제
    public DeleteTestCaseData.Result deleteTestCase(Long assignmentId, Long testcaseId) {
        return DeleteTestCaseData.Result.builder().build();
    }
}
