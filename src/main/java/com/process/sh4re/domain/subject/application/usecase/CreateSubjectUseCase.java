package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.CreateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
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
    private final UserRepository userRepository;

    public CreateSubjectData.Result createSubject(CreateSubjectData.Command command) {
        // 인가 검증: 교사만 과목 생성 가능
        subjectAccessPolicy.assertCanCreate(command.actor());
        
        // 입력값 trim 처리
        String name = command.name().trim();
        String description = command.description().trim();
        
        Subject subject = Subject.builder()
                .name(name)
                .description(description)
                .year(command.year())
                .grade(command.grade())
                .teacher(userRepository.getReferenceById(command.actor().userId()))
                .build();
        
        Subject savedSubject = subjectRepository.save(subject);
        return createSubjectDataMapper.toResult(savedSubject);
    }
}
