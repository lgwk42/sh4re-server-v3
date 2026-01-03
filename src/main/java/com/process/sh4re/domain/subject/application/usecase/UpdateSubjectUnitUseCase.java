package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.exception.UnitDescriptionBlankException;
import com.process.sh4re.domain.subject.exception.UnitTitleBlankException;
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
public class UpdateSubjectUnitUseCase {
    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    // 과목 단원 수정
    public UpdateSubjectUnitData.Result updateSubjectUnit(Long subjectId, Long unitId, UpdateSubjectUnitData.Command command) {
        // Subject 조회
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(SubjectNotFoundException::new);
        
        // 인가 검증: 교사이면서 자신의 과목에 속한 단원만 수정 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);
        
        // Unit 조회 및 Subject와의 연결 확인
        Unit unit = unitRepository.findByUnitIdAndSubjectId(unitId, subjectId)
                .orElseThrow(UnitNotFoundException::new);
        
        // 업데이트
        if (command.title() != null) {
            String title = command.title().trim();
            if (title.isBlank()) {
                throw new UnitTitleBlankException();
            }
            unit.setUnitTitle(title);
        }
        if (command.description() != null) {
            String description = command.description().trim();
            if (description.isBlank()) {
                throw new UnitDescriptionBlankException();
            }
            unit.setUnitDescription(description);
        }
        if (command.orderIndex() != null) {
            unit.setUnitOrderIndex(command.orderIndex());
        }
        
        Unit updatedUnit = unitRepository.save(unit);
        
        return UpdateSubjectUnitData.Result.builder()
                .title(updatedUnit.getUnitTitle())
                .description(updatedUnit.getUnitDescription())
                .orderIndex(updatedUnit.getUnitOrderIndex())
                .build();
    }
}
