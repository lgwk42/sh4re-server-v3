package com.process.sh4re.domain.assignment.application.usecase;

import com.process.sh4re.domain.assignment.application.data.FindAttachedFilesData;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindAttachedFilesUseCase {
    private final AssignmentRepository assignmentRepository;

    // 첨부 파일 조회
    public FindAttachedFilesData.Result findAttachedFiles(Long id) {
        return FindAttachedFilesData.Result.builder().build();
    }
}
