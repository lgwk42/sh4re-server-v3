package com.process.sh4re.domain.subject.application.usecase;

import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
import com.process.sh4re.domain.subject.exception.UnitDescriptionBlankException;
import com.process.sh4re.domain.subject.exception.UnitTitleBlankException;
import com.process.sh4re.domain.subject.policy.SubjectAccessPolicy;
import com.process.sh4re.domain.subject.repository.SubjectRepository;
import com.process.sh4re.domain.unit.domain.entity.Unit;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class CreateSubjectUnitUseCase {
    private final SubjectRepository subjectRepository;
    private final UnitRepository unitRepository;
    private final SubjectAccessPolicy subjectAccessPolicy;

    // 단원 과목 생성
    public CreateSubjectUnitData.Result createSubjectUnit(Long subjectId, CreateSubjectUnitData.Command command) {
        // Subject 조회
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(SubjectNotFoundException::new);
        
        // 인가 검증: 교사이면서 자신의 과목에만 단원 추가 가능
        subjectAccessPolicy.assertCanModify(command.actor(), subject);
        
        // 공백 검증 및 trim
        String title = command.title().trim();
        String description = command.description().trim();
        
        if (title.isBlank()) {
            throw new UnitTitleBlankException();
        }
        if (description.isBlank()) {
            throw new UnitDescriptionBlankException();
        }
        
        // 해당 과목의 최대 orderIndex 조회
        Integer maxOrderIndex = unitRepository.findMaxOrderIndexBySubjectId(subjectId);
        
        Unit unit = Unit.builder()
                .unitTitle(title)
                .unitDescription(description)
                .unitOrderIndex(maxOrderIndex + 1) // 최대 orderIndex + 1
                .subjectId(subjectId)
                .userId(command.actor().userId())
                .build();
        
        Unit savedUnit = unitRepository.save(unit);
        
        return CreateSubjectUnitData.Result.builder()
                .id(savedUnit.getUnitId())
                .title(savedUnit.getUnitTitle())
                .orderIndex(savedUnit.getUnitOrderIndex())
                .build();
    }
}
