package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteSubjectUnitUseCase {
    @SuppressWarnings("unused")
    private final SubjectRepository subjectRepository;

    // 과제 단원 삭제
    public void deleteSubjectUnit(Long subjectId, Long unitId) {

    }
}
