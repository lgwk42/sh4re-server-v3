package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.CreateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.Subject;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateSubjectUseCase {

    private final CreateSubjectDataMapper createSubjectDataMapper;

    public CreateSubjectData.CreateSubjectResult createSubject(CreateSubjectData.CreateSubjectCommand command) {
        // logic
        Subject savedSubject = new Subject();
        return createSubjectDataMapper.toResult(savedSubject);
    }
}
