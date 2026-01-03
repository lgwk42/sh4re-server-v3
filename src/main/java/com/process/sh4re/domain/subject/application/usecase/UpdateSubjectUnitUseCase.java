package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UpdateSubjectUnitUseCase {
    @SuppressWarnings("unused")
    private final SubjectRepository subjectRepository;

    // 과목 단원 수정
    public UpdateSubjectUnitData.Result updateSubjectUnit(Long subjectId, Long unitId, UpdateSubjectUnitData.Command command) {
        return UpdateSubjectUnitData.Result.builder().build();
    }
}
