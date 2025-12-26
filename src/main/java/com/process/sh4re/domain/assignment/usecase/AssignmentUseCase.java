package com.process.sh4re.domain.assignment.usecase;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

import com.process.sh4re.domain.assignment.dto.*;
import com.process.sh4re.domain.subject.legacy.usecase.SubjectUseCase;
import com.process.sh4re.domain.unit.usecase.UnitUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.assignment.statuscode.AssignmentStatusCode;
import com.process.sh4re.global.exception.AssignmentException;
import com.process.sh4re.domain.auth.usecase.AuthorizationUseCase;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.domain.unit.domain.Unit;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class AssignmentUseCase {
    private final AssignmentRepository assignmentRepository;
    private final UserAuthenticationHolder holder;
    private final SubjectUseCase subjectUseCase;
    private final UnitUseCase unitUseCase;
    private final AuthorizationUseCase authorizationUseCase;

    public Assignment save(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    public Optional<Assignment> findById(Long id) {
        return assignmentRepository.findById(id);
    }


    public void deleteById(Long id) {
        assignmentRepository.deleteById(id);
    }

    public void updateAssignment(Long assignmentId, String title, String description, String inputExample, String outputExample, LocalDateTime deadline, Long unitId) {
        Assignment assignment = getAssignmentById(assignmentId);
        authorizationUseCase.requireWriteAccess(assignment);

        // Unit 조회 (required)
        Unit unit = unitUseCase.getUnitById(unitId);
        authorizationUseCase.requireReadAccess(unit);

        // Unit이 해당 Assignment의 Subject에 속하는지 검증
        validateUnitBelongsToSubject(unit, assignment.getAssignmentSubject());

        assignment.setAssignmentTitle(title);
        assignment.setAssignmentDescription(description);
        assignment.setAssignmentInputExample(inputExample);
        assignment.setAssignmentOutputExample(outputExample);
        assignment.setAssignmentDeadline(deadline);
        assignment.setAssignmentUnit(unit);

        this.save(assignment);
    }

    public void deleteAssignment(Long assignmentId) {
        Assignment assignment = getAssignmentById(assignmentId);
        authorizationUseCase.requireWriteAccess(assignment);

        this.deleteById(assignmentId);
    }

    public Page<Assignment> getAllAssignmentsBySubjectId(Long subjectId, GetAllAssignmentsRequest request) {
        Subject subject = getSubjectById(subjectId);
        authorizationUseCase.requireReadAccess(subject);

        Pageable pageable = createPageable(request);
        return assignmentRepository.findAllBySubject(subject, pageable);
    }

    public Map<Assignment, LocalDate> getAssignment(Long assignmentId, LocalDate deadline) {
        Assignment assignment = getAssignmentById(assignmentId);
        authorizationUseCase.requireReadAccess(assignment);

        return Map.of(assignment, deadline);
    }

    public Assignment createAssignment(CreateAssignmentRequest request) {
        User user = holder.current();

        // Subject 조회
        Subject subject = getSubjectById(request.subjectId());
        authorizationUseCase.requireReadAccess(subject);

        // Unit 조회 (required)
        Unit unit = unitUseCase.getUnitById(request.unitId());
        authorizationUseCase.requireReadAccess(unit);

        // Unit이 해당 Subject에 속하는지 검증
        validateUnitBelongsToSubject(unit, subject);

        Assignment assignment = Assignment.builder()
                .assignmentTitle(request.assignmentTitle())
                .assignmentDescription(request.assignmentDescription())
                .assignmentInputExample(request.assignmentInputExample())
                .assignmentOutputExample(request.assignmentOutputExample())
                .assignmentDeadline(request.assignmentDeadline())
                .assignmentSubject(subject)
                .assignmentUnit(unit)
                .assignmentAuthor(user)
                .build();

        return this.save(assignment);
    }

    public void updateAssignment(UpdateAssignmentRequest request) {
        this.updateAssignment(
                request.assignmentId(),
                request.assignmentTitle(),
                request.assignmentDescription(),
                request.assignmentInputExample(),
                request.assignmentOutputExample(),
                request.assignmentDeadline(),
                request.unitId()
        );
    }

    public void deleteAssignment(DeleteAssignmentRequest request) {
        this.deleteAssignment(request.assignmentId());
    }

    private Assignment getAssignmentById(Long assignmentId) {
        if (assignmentId == null) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);

        Optional<Assignment> assignmentOpt = this.findById(assignmentId);
        if (assignmentOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);

        return assignmentOpt.get();
    }

    private Subject getSubjectById(Long subjectId) {
        if (subjectId == null) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);

        Optional<Subject> subjectOpt = subjectUseCase.findById(subjectId);
        if (subjectOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);

        return subjectOpt.get();
    }

    private void validateUnitBelongsToSubject(Unit unit, Subject subject) {
        if (!unit.getSubject().getSubjectId().equals(subject.getSubjectId())) {
            throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND); // 적절한 상태 코드로 변경 필요
        }
    }

    private Pageable createPageable(GetAllAssignmentsRequest request) {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        return PageRequest.of(request.page(), request.size(), sort);
    }

}