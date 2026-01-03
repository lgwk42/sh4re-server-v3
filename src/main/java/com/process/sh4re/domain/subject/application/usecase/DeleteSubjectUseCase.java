package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.application.mapper.DeleteSubjectDataMapper;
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
public class DeleteSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final DeleteSubjectDataMapper deleteSubjectDataMapper;
    private final SubjectAccessPolicy subjectAccessPolicy;

    public DeleteSubjectData.Result deleteSubject(DeleteSubjectData.Command command) {
        Subject subject = subjectRepository.findById(command.subjectId())
                .orElseThrow(SubjectNotFoundException::new);
        
        // 인가 검증: 교사이면서 자신의 과목만 삭제 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);
        
        subjectRepository.delete(subject);
        
        return deleteSubjectDataMapper.toResult(subject);
    }
}
