package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.application.mapper.UpdateSubjectDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class UpdateSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final UpdateSubjectDataMapper updateSubjectDataMapper;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public UpdateSubjectData.Result updateSubject(UpdateSubjectData.Command command) {
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);
        
        // 인가 검증: 교사이면서 자신의 과목만 수정 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);
        
        subject.updateInfo(command.name(), command.year(), command.description(), command.grade());
        
        Subject updatedSubject = subjectRepository.save(subject);
        return updateSubjectDataMapper.toResult(updatedSubject);
    }
}
