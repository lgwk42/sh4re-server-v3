//package com.process.sh4re.domain.handout.legacy.usecase;
//
//import java.util.List;
//import java.util.Optional;
//
//import com.process.sh4re.domain.handout.dto.*;
//import com.process.sh4re.domain.handout.legacy.dto.*;
//import com.process.sh4re.domain.subject.legacy.usecase.SubjectUseCase;
//import com.process.sh4re.domain.unit.usecase.UnitUseCase;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import com.process.sh4re.global.util.UserAuthenticationHolder;
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.handout.domain.Handout;
//import com.process.sh4re.domain.subject.domain.Subject;
//import com.process.sh4re.domain.handout.statuscode.HandoutStatusCode;
//import com.process.sh4re.global.exception.HandoutException;
//import com.process.sh4re.domain.handout.repository.HandoutRepository;
//import com.process.sh4re.domain.unit.domain.Unit;
//import com.process.sh4re.domain.auth.usecase.UserUseCase;
//import com.process.sh4re.domain.auth.usecase.AuthorizationUseCase;
//
//@Service
//@Transactional(transactionManager = "tenantTransactionManager")
//@RequiredArgsConstructor
//public class HandoutUseCase {
//    private final HandoutRepository handoutRepository;
//    private final UserAuthenticationHolder holder;
//    private final SubjectUseCase subjectUseCase;
//    private final UnitUseCase unitUseCase;
//    private final UserUseCase userUseCase;
//    private final AuthorizationUseCase authorizationUseCase;
//
//    public Handout save(Handout handout) {
//        return handoutRepository.save(handout);
//    }
//
//    public Optional<Handout> findById(Long id) {
//        return handoutRepository.findById(id);
//    }
//
//    public void deleteById(Long id) {
//        handoutRepository.deleteById(id);
//    }
//
//    public List<Handout> findAllByUnitId(Long unitId) {
//        return handoutRepository.findAllByUnitIdOrderByCreatedAtDesc(unitId);
//    }
//
//    public GetAllHandoutsResponse getAllHandouts(Long subjectId, GetAllHandoutsRequest request) {
//        Subject subject = getSubjectById(subjectId);
//        authorizationUseCase.requireReadAccess(subject);
//
//        Pageable pageable = createPageable(request);
//        Page<Handout> handoutPage = handoutRepository.findAllBySubject(subject, pageable);
//
//        return GetAllHandoutsResponse.from(handoutPage);
//    }
//
//    public CreateHandoutResponse createHandout(CreateHandoutRequest request) {
//        User user = holder.current();
//
//        // Subject 조회
//        Subject subject = getSubjectById(request.subjectId());
//        authorizationUseCase.requireReadAccess(subject);
//
//        // Unit 조회
//        Unit unit = unitUseCase.getUnitById(request.unitId());
//        authorizationUseCase.requireReadAccess(unit);
//
//        Handout newHandout = request.toEntity(user.getId(), subject, unit);
//        this.save(newHandout);
//        return new CreateHandoutResponse(newHandout.getId());
//    }
//
//    public GetHandoutResponse getHandout(Long id) {
//        // handout 조회
//        Handout handout = getHandoutById(id);
//        authorizationUseCase.requireReadAccess(handout);
//
//        // 작성자 정보 조회
//        User author = userUseCase.getUserOrElseThrow(handout.getAuthorId());
//
//        return GetHandoutResponse.from(handout, author);
//    }
//
//    public void updateHandout(Long handoutId, UpdateHandoutRequest request) {
//        // 아래 함수를 통해 존재하는지 확인하고 권한까지 검증
//        Handout handout = getHandoutById(handoutId);
//        authorizationUseCase.requireWriteAccess(handout);
//
//        // Subject 조회
//        Subject subject = getSubjectById(request.subjectId());
//        authorizationUseCase.requireReadAccess(subject);
//
//        // Unit 조회 (optional)
//        Unit unit = getUnitOrNull(request.unitId());
//
//        Handout updatedHandout = request.toEntity(handout);
//        updatedHandout.setSubject(subject);
//        updatedHandout.setUnit(unit);
//        this.save(updatedHandout);
//    }
//
//    public void deleteHandout(Long handoutId) {
//        // get하면서 존재하는지 확인, 권한 검증
//        Handout handout = getHandoutById(handoutId);
//        authorizationUseCase.requireWriteAccess(handout);
//        this.deleteById(handoutId);
//    }
//
//    private Subject getSubjectById(Long subjectId) {
//        if (subjectId == null) throw HandoutException.of(HandoutStatusCode.HANDOUT_NOT_FOUND);
//
//        Optional<Subject> subjectOpt = subjectUseCase.findById(subjectId);
//        if (subjectOpt.isEmpty()) throw HandoutException.of(HandoutStatusCode.HANDOUT_NOT_FOUND);
//
//        return subjectOpt.get();
//    }
//
//    private Unit getUnitOrNull(Long unitId) {
//        return unitId != null ? unitUseCase.findById(unitId).orElse(null) : null;
//    }
//
//    private Handout getHandoutById(Long handoutId) {
//        Optional<Handout> handoutOpt = this.findById(handoutId);
//        if (handoutOpt.isEmpty()) {
//            throw HandoutException.of(HandoutStatusCode.HANDOUT_NOT_FOUND);
//        }
//        return handoutOpt.get();
//    }
//
//    private Pageable createPageable(GetAllHandoutsRequest req) {
//        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
//        return PageRequest.of(req.page(), req.size(), sort);
//    }
//}