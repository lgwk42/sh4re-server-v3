package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.UpdateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UpdateSubjectUseCase {

    @SuppressWarnings("unused")
    private final SubjectRepository subjectRepository;
    private final UpdateSubjectDataMapper updateSubjectDataMapper;

    public UpdateSubjectData.Result updateSubject(UpdateSubjectData.Command command) {
        // logic
        Subject updatedSubject = new Subject();
        return updateSubjectDataMapper.toResult(updatedSubject);
    }
}
