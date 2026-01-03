package com.process.sh4re.domain.assignment.application.usecase.legacy;

import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindAssignmentDetailedUseCase {
    private final AssignmentRepository assignmentRepository;

    // 과제 상세 정보 검색
    public FindAssignmentDetailedData.Result findAssignmentDetailed(Long id) {
        return FindAssignmentDetailedData.Result.builder().build();
    }
}
