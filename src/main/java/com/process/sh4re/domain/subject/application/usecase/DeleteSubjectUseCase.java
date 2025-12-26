package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.application.mapper.DeleteSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final DeleteSubjectDataMapper deleteSubjectDataMapper;

    public DeleteSubjectData.DeleteSubjectResult deleteSubject(DeleteSubjectData.DeleteSubjectCommand command) {
        // logic
        Subject deletedSubject = new Subject();
        return deleteSubjectDataMapper.toResult(deletedSubject);
    }
}
