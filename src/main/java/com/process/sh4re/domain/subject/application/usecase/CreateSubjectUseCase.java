package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.CreateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateSubjectUseCase {

    private final CreateSubjectDataMapper createSubjectDataMapper;

    public CreateSubjectData.Result createSubject(CreateSubjectData.Command command) {
        // logic
        Subject savedSubject = new Subject();
        return createSubjectDataMapper.toResult(savedSubject);
    }
}
