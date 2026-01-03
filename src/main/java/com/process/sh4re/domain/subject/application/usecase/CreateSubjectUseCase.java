package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.CreateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectDescriptionBlankException;
import com.process.sh4re.domain.subject.exception.SubjectNameBlankException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class CreateSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final CreateSubjectDataMapper createSubjectDataMapper;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public CreateSubjectData.Result createSubject(CreateSubjectData.Command command) {
        // 인가 검증: 교사만 과목 생성 가능
        subjectAccessPolicy.assertCanCreate(command.actor());
        
        // 공백 검증 및 trim
        String name = command.name().trim();
        String description = command.description().trim();
        
        if (name.isBlank()) {
            throw new SubjectNameBlankException();
        }
        if (description.isBlank()) {
            throw new SubjectDescriptionBlankException();
        }
        
        Subject subject = Subject.builder()
                .name(name)
                .description(description)
                .year(command.year())
                .grade(command.grade())
                .teacherId(command.actor().userId())
                .build();
        
        Subject savedSubject = subjectRepository.save(subject);
        return createSubjectDataMapper.toResult(savedSubject);
    }
}
