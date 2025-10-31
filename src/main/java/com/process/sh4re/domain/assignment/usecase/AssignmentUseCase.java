package com.process.sh4re.domain.assignment.usecase;

import java.time.LocalDateTime;
import java.util.Optional;

import com.process.sh4re.domain.subject.usecase.SubjectUseCase;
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
import com.process.sh4re.domain.assignment.dto.CreateAssignmentResponse;
import com.process.sh4re.domain.assignment.dto.CreateAssignmentReq;
import com.process.sh4re.domain.assignment.dto.GetAllAssignmentsRequest;
import com.process.sh4re.domain.assignment.dto.GetAllAssignmentsResponse;
import com.process.sh4re.domain.assignment.dto.GetAssignmentRes;
import com.process.sh4re.domain.assignment.dto.UpdateAssignmentReq;
import com.process.sh4re.domain.assignment.dto.DeleteAssignmentReq;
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
    validateUnitBelongsToSubject(unit, assignment.getSubject());
    
    assignment.setTitle(title);
    assignment.setDescription(description);
    assignment.setInputExample(inputExample);
    assignment.setOutputExample(outputExample);
    assignment.setDeadline(deadline);
    assignment.setUnit(unit);

    this.save(assignment);
  }

  public void deleteAssignment(Long assignmentId) {
    Assignment assignment = getAssignmentById(assignmentId);
    authorizationUseCase.requireWriteAccess(assignment);
    
    this.deleteById(assignmentId);
  }

  public GetAllAssignmentsResponse getAllAssignmentsBySubjectId(Long subjectId, GetAllAssignmentsRequest req) {
    Subject subject = getSubjectById(subjectId);
    authorizationUseCase.requireReadAccess(subject);
    
    Pageable pageable = createPageable(req);
    Page<Assignment> assignmentPage = assignmentRepository.findAllBySubject(subject, pageable);
    
    return GetAllAssignmentsResponse.from(assignmentPage);
  }

  public GetAssignmentRes getAssignment(Long assignmentId) {
    Assignment assignment = getAssignmentById(assignmentId);
    authorizationUseCase.requireReadAccess(assignment);
    
    return new GetAssignmentRes(assignment);
  }

  public CreateAssignmentResponse createAssignment(CreateAssignmentReq req) {
    User user = holder.current();

    // Subject 조회
    Subject subject = getSubjectById(req.subjectId());
    authorizationUseCase.requireReadAccess(subject);

    // Unit 조회 (required)
    Unit unit = unitUseCase.getUnitById(req.unitId());
    authorizationUseCase.requireReadAccess(unit);
    
    // Unit이 해당 Subject에 속하는지 검증
    validateUnitBelongsToSubject(unit, subject);

    Assignment assignment = Assignment.builder()
        .title(req.title())
        .description(req.description())
        .inputExample(req.inputExample())
        .outputExample(req.outputExample())
        .deadline(req.deadline())
        .subject(subject)
        .unit(unit)
        .authorId(user.getId())
        .build();
    
    Assignment savedAssignment = this.save(assignment);
    return new CreateAssignmentResponse(savedAssignment.getId());
  }

  public void updateAssignment(UpdateAssignmentReq req) {
    this.updateAssignment(
        req.id(),
        req.title(),
        req.description(),
        req.inputExample(),
        req.outputExample(),
        req.deadline(),
        req.unitId()
    );
  }

  public void deleteAssignment(DeleteAssignmentReq req) {
    this.deleteAssignment(req.id());
  }

  private Assignment getAssignmentById(Long assignmentId) {
    if(assignmentId == null) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);

    Optional<Assignment> assignmentOpt = this.findById(assignmentId);
    if(assignmentOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
    
    return assignmentOpt.get();
  }
  
  private Subject getSubjectById(Long subjectId) {
    if(subjectId == null) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
    
    Optional<Subject> subjectOpt = subjectUseCase.findById(subjectId);
    if(subjectOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
    
    return subjectOpt.get();
  }
  
  private void validateUnitBelongsToSubject(Unit unit, Subject subject) {
    if (!unit.getSubject().getId().equals(subject.getId())) {
      throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND); // 적절한 상태 코드로 변경 필요
    }
  }
  
  private Pageable createPageable(GetAllAssignmentsRequest req) {
    Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
    return PageRequest.of(req.page(), req.size(), sort);
  }
  
}