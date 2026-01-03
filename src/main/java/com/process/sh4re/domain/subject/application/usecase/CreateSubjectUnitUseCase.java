package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateSubjectUnitUseCase {
    @SuppressWarnings("unused")
    private final SubjectRepository subjectRepository;

    // 단원 과목 생성
    public CreateSubjectUnitData.Result createSubjectUnit(Long id, CreateSubjectUnitData.Command command) {
        return CreateSubjectUnitData.Result.builder().build();
    }
}
