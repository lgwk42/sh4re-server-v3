package com.process.sh4re.domain.unit.usecase;

import java.util.List;
import java.util.Optional;

import com.process.sh4re.domain.subject.legacy.usecase.SubjectUseCase;
import com.process.sh4re.domain.unit.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.unit.domain.Unit;
import com.process.sh4re.domain.unit.statuscode.UnitStatusCode;
import com.process.sh4re.global.exception.UnitException;
import com.process.sh4re.domain.unit.repository.UnitRepository;
import com.process.sh4re.domain.auth.usecase.AuthorizationUseCase;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class UnitUseCase {
    private final UnitRepository unitRepository;
    private final UserAuthenticationHolder holder;
    private final SubjectUseCase subjectUseCase;
    private final AuthorizationUseCase authorizationUseCase;

    public Unit save(Unit unit) {
        return unitRepository.save(unit);
    }

    public Optional<Unit> findById(Long id) {
        return unitRepository.findById(id);
    }

    public List<Unit> findAllBySubjectId(Long subjectId) {
        return unitRepository.findAllBySubjectIdOrderByOrderIndex(subjectId);
    }

    public List<Unit> findAllByAuthorId(Long authorId) {
        return unitRepository.findAllByAuthorId(authorId);
    }


    public void deleteById(Long id) {
        unitRepository.deleteById(id);
    }

    public Unit createUnit(Long subjectId, String title, String description, Integer orderIndex) {
        User user = holder.current();
        Subject subject = getSubjectById(subjectId);
        authorizationUseCase.requireReadAccess(subject);

        Unit unit = Unit.builder()
                .title(title)
                .description(description)
                .orderIndex(orderIndex)
                .subject(subject)
                .authorId(user.getId())
                .build();

        return this.save(unit);
    }

    public Unit updateUnit(Long id, String title, String description, Integer orderIndex) {
        Unit unit = getUnitById(id);
        authorizationUseCase.requireWriteAccess(unit);

        unit.setTitle(title);
        unit.setDescription(description);
        unit.setOrderIndex(orderIndex);

        return this.save(unit);
    }

    public void deleteUnit(Long id) {
        Unit unit = getUnitById(id);
        authorizationUseCase.requireWriteAccess(unit);
        this.deleteById(id);
    }

    public GetAllUnitsResponse getAllUnitsBySubjectId(Long subjectId) {
        Subject subject = getSubjectById(subjectId);
        authorizationUseCase.requireReadAccess(subject);
        List<Unit> units = this.findAllBySubjectId(subject.getId());
        return new GetAllUnitsResponse(units);
    }

    public GetUnitResponse getUnit(Long id) {
        Unit unit = getUnitById(id);
        authorizationUseCase.requireReadAccess(unit);
        return new GetUnitResponse(unit);
    }

    public CreateUnitResponse createUnit(CreateUnitRequest request) {
        Unit unit = this.createUnit(
                request.subjectId(),
                request.title(),
                request.description(),
                request.orderIndex()
        );
        return new CreateUnitResponse(unit.getId());
    }

    public void updateUnit(UpdateUnitRequest request) {
        this.updateUnit(
                request.id(),
                request.title(),
                request.description(),
                request.orderIndex()
        );
    }

    public void deleteUnit(DeleteUnitRequest request) {
        this.deleteUnit(request.id());
    }

    public Unit getUnitById(Long unitId) {
        if (unitId == null) throw UnitException.of(UnitStatusCode.UNIT_NOT_FOUND);
        Optional<Unit> unitOpt = this.findById(unitId);
        if (unitOpt.isEmpty()) throw UnitException.of(UnitStatusCode.UNIT_NOT_FOUND);
        return unitOpt.get();
    }

    private Subject getSubjectById(Long subjectId) {
        if (subjectId == null) throw UnitException.of(UnitStatusCode.UNIT_NOT_FOUND);

        Optional<Subject> subjectOpt = subjectUseCase.findById(subjectId);
        if (subjectOpt.isEmpty()) throw UnitException.of(UnitStatusCode.UNIT_NOT_FOUND);

        return subjectOpt.get();
    }
}