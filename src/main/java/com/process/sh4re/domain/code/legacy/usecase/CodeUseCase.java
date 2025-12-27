//package com.process.sh4re.domain.code.legacy.usecase;
//
//import com.process.sh4re.domain.ai.usecase.OpenAIUseCase;
//import com.process.sh4re.domain.assignment.domain.Assignment;
//import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
//import com.process.sh4re.domain.assignment.usecase.AssignmentUseCase;
//import com.process.sh4re.domain.auth.domain.User;
//import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
//import com.process.sh4re.domain.auth.usecase.AuthorizationUseCase;
//import com.process.sh4re.domain.auth.usecase.UserUseCase;
//import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
//import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
//import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
//import com.process.sh4re.domain.code.domain.Code;
//import com.process.sh4re.domain.code.domain.CodeLike;
//import com.process.sh4re.domain.code.legacy.dto.*;
//import com.process.sh4re.domain.code.repository.CodeLikeRepository;
//import com.process.sh4re.domain.code.repository.CodeRepository;
//import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
//import com.process.sh4re.domain.subject.usecase.SubjectUseCase;
//import com.process.sh4re.global.exception.AssignmentException;
//import com.process.sh4re.global.exception.AuthException;
//import com.process.sh4re.global.exception.ClassPlacementException;
//import com.process.sh4re.global.exception.CodeException;
//import com.process.sh4re.global.util.UserAuthenticationHolder;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//@Transactional(transactionManager = "tenantTransactionManager")
//@RequiredArgsConstructor
//public class CodeUseCase {
//    private final CodeRepository codeRepository;
//    private final CodeLikeRepository codeLikeRepository;
//    private final UserAuthenticationHolder holder;
//    private final ClassPlacementUseCase classPlacementUseCase;
//    private final OpenAIUseCase openAIUseCase;
//    private final AssignmentUseCase assignmentUseCase;
//    private final UserUseCase userUseCase;
//    private final SubjectUseCase subjectUseCase;
//    private final AuthorizationUseCase authorizationUseCase;
//
//    public Code save(Code code) {
//        return codeRepository.save(code);
//    }
//
//    public Optional<Code> findById(Long id) {
//        return codeRepository.findById(id);
//    }
//
//    public void deleteById(Long id) {
//        codeRepository.deleteById(id);
//    }
//
//    public GetAllCodesResponse getAllCodes(GetAllCodesRequest request) {
//        User user = holder.current();
//        Optional<ClassPlacement> classPlacementOpt = classPlacementUseCase.findLatestClassPlacementByUserId(user.getId());
//        if (classPlacementOpt.isEmpty())
//            throw ClassPlacementException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
//        ClassPlacement classPlacement = classPlacementOpt.get();
//
//        // 페이지네이션 설정
//        Pageable pageable = createPageable(request);
//
//        // 같은 반의 마감 기한이 지난 과제의 코드만 페이지네이션으로 조회
//        Page<Code> codePage = codeRepository.findAllBySchoolYearAndGradeAndClassNumberWithExpiredAssignments(
//                classPlacement.getSchoolYear(),
//                classPlacement.getGrade(),
//                classPlacement.getClassNumber(),
//                java.time.LocalDateTime.now(),
//                pageable
//        );
//
//        // 필요한 데이터를 서비스 레이어에서 미리 조회
//        List<GetAllCodesResponse.CodeWithDetails> codeDetails = codePage.getContent().stream()
//                .map(code -> {
//                    Long likeCount = getLikeCount(code.getId());
//                    User author = userUseCase.getUserOrElseThrow(code.getAuthorId());
//                    ClassPlacement authorClass = classPlacementUseCase.findLatestClassPlacementByUserIdOrElseThrow(code.getAuthorId());
//                    return GetAllCodesResponse.CodeWithDetails.from(code, likeCount, author, authorClass);
//                })
//                .toList();
//
//        // 좋아요 순으로 정렬이 필요한 경우 서비스 레이어에서 추가 정렬
//        if (request.getSortTypeEnum() == GetAllCodesRequest.SortType.LIKES) {
//            codeDetails = codeDetails.stream()
//                    .sorted((a, b) -> Long.compare(b.likeCount(), a.likeCount()))
//                    .toList();
//        }
//
//        // 페이지 정보 생성
//        GetAllCodesResponse.PageInfo pageInfo = new GetAllCodesResponse.PageInfo(
//                codePage.getNumber(),
//                codePage.getTotalPages(),
//                codePage.getTotalElements(),
//                codePage.getSize(),
//                codePage.hasNext(),
//                codePage.hasPrevious()
//        );
//
//        return GetAllCodesResponse.from(codeDetails, pageInfo);
//    }
//
//    public CreateCodeResponse createCode(CreateCodeRequest request) {
//        User user = holder.current();
//
//        // ClassPlacement 조회
//        ClassPlacement classPlacement = classPlacementUseCase.findLatestClassPlacementByUserIdOrElseThrow(user.getId());
//
//        Assignment assignment = null;
//        if (request.assignmentId() != null) {
//            // Assignment 조회
//            Optional<Assignment> assignmentOpt = assignmentUseCase.findById(request.assignmentId());
//            if (assignmentOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
//            assignment = assignmentOpt.get();
//            if (!authorizationUseCase.canAccessSubject(assignment.getSubject()))
//                throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
//        }
//
//        String finalDescription = request.description();
//
//        // AI 자동 생성 옵션이 true인 경우 OpenAI로 설명 생성
//        if (Boolean.TRUE.equals(request.useAIDescription())) {
//            try {
//                String assignmentTitle = assignment != null ? assignment.getTitle() : "";
//                finalDescription = openAIUseCase.generateCodeDescription(
//                        request.code(),
//                        request.language(),
//                        assignmentTitle
//                );
//            } catch (Exception e) {
//                // AI 생성 실패시 기존 description 사용 (fallback은 OpenAIService에서 처리)
//                finalDescription = request.description();
//            }
//        }
//
//        // 수정된 toEntity 메서드 호출
//        Code newCode = request.toEntityWithDescription(user.getId(), classPlacement, assignment, finalDescription);
//        this.save(newCode);
//        return new CreateCodeResponse(newCode.getId());
//    }
//
//    public GetCodeResponse getCode(Long id) {
//        User user = holder.current();
//        Code code = getCodeById(id);
//        authorizationUseCase.requireReadAccess(code);
//        Long likeCount = getLikeCount(id);
//        boolean isLikedByUser = isLikedByUser(id, user.getId());
//
//        // 작성자 정보 조회
//        User author = userUseCase.getUserOrElseThrow(code.getAuthorId());
//        ClassPlacement authorClass = classPlacementUseCase.findLatestClassPlacementByUserIdOrElseThrow(code.getAuthorId());
//
//        return GetCodeResponse.from(code, likeCount, isLikedByUser, author, authorClass);
//    }
//
//    public void updateCode(Long codeId, UpdateCodeRequest request) {
//        Code code = getCodeById(codeId);
//        authorizationUseCase.requireWriteAccess(code);
//
//        Code newCode = request.toEntity(code);
//        this.save(newCode);
//    }
//
//    public void deleteCode(Long codeId) {
//        Code code = getCodeById(codeId);
//        authorizationUseCase.requireWriteAccess(code);
//        this.deleteById(codeId);
//    }
//
//    public ToggleLikeResponse toggleLike(Long codeId) {
//        User user = holder.current();
//        Code code = getCodeById(codeId);
//        authorizationUseCase.requireReadAccess(code);
//
//        Optional<CodeLike> codeLikeOpt = codeLikeRepository.findByCodeIdAndUserId(codeId, user.getId());
//        boolean isLiked;
//
//        if (codeLikeOpt.isPresent()) {
//            codeLikeRepository.delete(codeLikeOpt.get());
//            isLiked = false;
//        } else {
//            CodeLike newCodeLike = CodeLike.builder()
//                    .codeId(codeId)
//                    .userId(user.getId())
//                    .build();
//            codeLikeRepository.save(newCodeLike);
//            isLiked = true;
//        }
//
//        Long likeCount = codeLikeRepository.countByCodeId(codeId);
//        return new ToggleLikeResponse(isLiked, likeCount);
//    }
//
//    public Long getLikeCount(Long codeId) {
//        return codeLikeRepository.countByCodeId(codeId);
//    }
//
//    public boolean isLikedByUser(Long codeId, Long userId) {
//        return codeLikeRepository.existsByCodeIdAndUserId(codeId, userId);
//    }
//
//    private Code getCodeById(Long codeId) {
//        if (codeId == null) throw CodeException.of(CodeStatusCode.CODE_NOT_FOUND);
//        Optional<Code> codeOpt = this.findById(codeId);
//        if (codeOpt.isEmpty()) throw CodeException.of(CodeStatusCode.CODE_NOT_FOUND);
//        return codeOpt.get();
//    }
//
//    private Pageable createPageable(GetAllCodesRequest request) {
//        // 좋아요 순 정렬은 서비스 레이어에서 처리하므로 기본 정렬만 적용
//        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
//        return PageRequest.of(request.page(), request.size(), sort);
//    }
//}