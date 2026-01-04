package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.unit.exception.UnitNotFoundException;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class DeleteSubjectUnitUseCase {
    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    // 과제 단원 삭제
    public void deleteSubjectUnit(Actor actor, Long subjectId, Long unitId) {
        // Subject 조회
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(SubjectNotFoundException::new);
        
        // 인가 검증: 교사이면서 자신의 과목에 속한 단원만 삭제 가능
        subjectAccessPolicy.assertCanModify(actor, subject);
        
        // Unit 조회 및 Subject와의 연결 확인
        Unit unit = unitRepository.findByUnitIdAndSubject_Id(unitId, subjectId)
                .orElseThrow(UnitNotFoundException::new);
        
        // 삭제
        unitRepository.delete(unit);
    }
}
