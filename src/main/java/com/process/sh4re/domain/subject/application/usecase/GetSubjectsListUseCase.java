package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.mapper.GetSubjectsListDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(transactionManager = "tenantTransactionManager", readOnly = true)
@RequiredArgsConstructor
public class GetSubjectsListUseCase {

    private final SubjectAccessPolicy subjectAccessPolicy;
    private final GetSubjectsListDataMapper getSubjectsListDataMapper;

    public GetSubjectsListData.Result getSubjectsList(GetSubjectsListData.Command command) {
        // Policy에서 조회 가능한 과목 목록 조회
        List<Subject> subjects = subjectAccessPolicy.getAccessibleSubjects(command.actor());
        
        return getSubjectsListDataMapper.toResult(subjects);
    }
}
