package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.mapper.GetSubjectsListDataMapper;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.domain.enums.Role;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional(transactionManager = "tenantTransactionManager", readOnly = true)
@RequiredArgsConstructor
public class GetSubjectsListUseCase {

    private final SubjectRepository subjectRepository;
    private final UserAuthenticationHolder userAuthenticationHolder;
    private final GetSubjectsListDataMapper getSubjectsListDataMapper;

    public GetSubjectsListData.Result getSubjectsList(GetSubjectsListData.Command command) {
        AuthUser authUser = userAuthenticationHolder.current();

        List<Subject> subjects = List.of(new Subject());
        
        // 선생님이면 자신이 만든 과목 조회, 학생이면 자신이 속한 과목 조회
        if (authUser.role() == Role.TEACHER) {
            // TODO: 선생님이 만든 과목 조회 쿼리 필요
        } else {
            // TODO: 학생이 속한 과목 조회 필요
        }
        
        return getSubjectsListDataMapper.toResult(subjects);
    }
}
