package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.UpdateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final UpdateSubjectDataMapper updateSubjectDataMapper;

    public UpdateSubjectData.UpdateSubjectResult updateSubject(UpdateSubjectData.UpdateSubjectCommand command) {
        // logic
        Subject updatedSubject = new Subject();
        return updateSubjectDataMapper.toResult(updatedSubject);
    }
}
