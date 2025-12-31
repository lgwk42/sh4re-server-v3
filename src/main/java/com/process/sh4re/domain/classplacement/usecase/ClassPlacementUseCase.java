//package com.process.sh4re.domain.classplacement.usecase;
//
//import com.process.sh4re.domain.subject.exception.SubjectNotFoundException;
//import com.process.sh4re.global.exception.ApplicationException;
//import java.util.List;
//import java.util.Optional;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
//import com.process.sh4re.domain.classplacement.repository.ClassPlacementRepository;
//
//@Service
//@Transactional(
//        transactionManager = "tenantTransactionManager"
//)
//@RequiredArgsConstructor
//public class ClassPlacementUseCase {
//    private final ClassPlacementRepository classPlacementRepository;
//
//    public ClassPlacement save(ClassPlacement classPlacement) {
//        return classPlacementRepository.save(classPlacement);
//    }
//
//    public Optional<ClassPlacement> findLatestClassPlacementByUserId(Long userId) {
//        return classPlacementRepository.findTop1ByUserIdOrderByClassPlacementCreatedAtDesc(userId);
//    }
//
//    public ClassPlacement findLatestClassPlacementByUserIdOrElseThrow(Long userId) {
//        if (userId == null) throw new SubjectNotFoundException();
//
//        Optional<ClassPlacement> classPlacementOpt = classPlacementRepository.findTop1ByUserIdOrderByClassPlacementCreatedAtDesc(userId);
//        if (classPlacementOpt.isEmpty())
//            throw ApplicationException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND.getHttpStatus());
//
//        return classPlacementOpt.get();
//    }
//
//    public List<ClassPlacement> findAllByUserId(Long userId) {
//        return classPlacementRepository.findAllByUserId(userId);
//    }
//
//    public Optional<ClassPlacement> findById(Long id) {
//        return classPlacementRepository.findById(id);
//    }
//}
