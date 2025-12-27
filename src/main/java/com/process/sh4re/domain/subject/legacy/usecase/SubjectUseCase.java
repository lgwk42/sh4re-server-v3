//package com.process.sh4re.domain.subject.legacy.usecase;
//
//import java.util.List;
//import java.util.Optional;
//
//import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
//import com.process.sh4re.domain.subject.dto.*;
//import com.process.sh4re.domain.subject.legacy.dto.*;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import com.process.sh4re.global.util.UserAuthenticationHolder;
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.subject.domain.entity.Subject;
//import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
//import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
//import com.process.sh4re.domain.subject.statuscode.SubjectStatusCode;
//import com.process.sh4re.global.exception.AuthException;
//import com.process.sh4re.global.exception.ClassPlacementException;
//import com.process.sh4re.global.exception.SubjectException;
//import com.process.sh4re.domain.subject.repository.SubjectRepository;
//
//@Service
//@Transactional(transactionManager = "tenantTransactionManager")
//@RequiredArgsConstructor
//public class SubjectUseCase {
//    private final SubjectRepository subjectRepository;
//    private final UserAuthenticationHolder holder;
//    private final ClassPlacementUseCase classPlacementUseCase;
//
//    public Subject save(Subject subject) {
//        return subjectRepository.save(subject);
//    }
//
//    public Optional<Subject> findById(Long id) {
//        return subjectRepository.findById(id);
//    }
//
//
//    public void deleteById(Long id) {
//        subjectRepository.deleteById(id);
//    }
//
//    public GetAllSubjectsResponse getAllSubjects() {
//        User user = holder.current();
//        Optional<ClassPlacement> classPlacementOpt = classPlacementUseCase.findLatestClassPlacementByUserId(user.getId());
//        if (classPlacementOpt.isEmpty())
//            throw ClassPlacementException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
//        ClassPlacement classPlacement = classPlacementOpt.get();
//        List<Subject> subjects = subjectRepository
//                .findAllByGradeAndClassNumberAndSchoolYear(
//                        classPlacement.getGrade(),
//                        classPlacement.getClassNumber(),
//                        classPlacement.getSchoolYear()
//                );
//        return new GetAllSubjectsResponse(subjects);
//    }
//
//    public CreateSubjectResponse createSubject(CreateSubjectRequest request) {
//        User user = holder.current();
//        Subject newSubject = request.toEntity(user.getId());
//        this.save(newSubject);
//        return new CreateSubjectResponse(newSubject.getId());
//    }
//
//    public void updateSubject(UpdateSubjectRequest request) {
//        Subject subject = getSubjectById(request.id());
//        // 권한 검사는 호출하는 쪽에서 처리
//        Subject newSubject = request.toEntity(subject);
//        this.save(newSubject);
//    }
//
//    public void deleteSubject(DeleteSubjectRequest request) {
//        User user = holder.current();
//        Optional<Subject> subjectOpt = this.findById(request.id());
//        if (subjectOpt.isEmpty()) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
//        Subject subject = subjectOpt.get();
//        if (!subject.getAuthorId().equals(user.getId())) throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
//        this.deleteById(request.id());
//    }
//
//    private Subject getSubjectById(Long subjectId) {
//        if (subjectId == null) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
//
//        Optional<Subject> subjectOpt = this.findById(subjectId);
//        if (subjectOpt.isEmpty()) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
//
//        return subjectOpt.get();
//    }
//}
