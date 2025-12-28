package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteSubjectUnitUseCase {
    private final SubjectRepository subjectRepository;

    // 과제 단원 삭제
    public void deleteSubjectUnit(Long subjectId, Long unitId) {

    }
}
