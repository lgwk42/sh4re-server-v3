package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.application.mapper.DeleteSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteSubjectUseCase {

    @SuppressWarnings("unused")
    private final SubjectRepository subjectRepository;
    private final DeleteSubjectDataMapper deleteSubjectDataMapper;

    public DeleteSubjectData.Result deleteSubject(DeleteSubjectData.Command command) {
        // logic
        Subject deletedSubject = new Subject();
        return deleteSubjectDataMapper.toResult(deletedSubject);
    }
}
