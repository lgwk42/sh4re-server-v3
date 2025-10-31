package com.process.sh4re.domain.assignment.usecase;

import java.time.LocalDateTime;
import java.util.Optional;

import com.process.sh4re.domain.subject.usecase.SubjectService;
import com.process.sh4re.domain.unit.usecase.UnitService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.common.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.exception.status_code.AssignmentStatusCode;
import com.process.sh4re.exception.exception.AssignmentException;
import com.process.sh4re.domain.auth.usecase.AuthorizationService;
import com.process.sh4re.domain.assignment.repository.AssignmentRepository;
import com.process.sh4re.dto.assignment.CreateAssignmentResponse;
import com.process.sh4re.dto.assignment.createAssignment.CreateAssignmentReq;
import com.process.sh4re.dto.assignment.getAllAssignments.GetAllAssignmentsReq;
import com.process.sh4re.dto.assignment.getAllAssignments.GetAllAssignmentsRes;
import com.process.sh4re.dto.assignment.getAssignment.GetAssignmentRes;
import com.process.sh4re.dto.assignment.updateAssignment.UpdateAssignmentReq;
import com.process.sh4re.dto.assignment.deleteAssignment.DeleteAssignmentReq;
import com.process.sh4re.domain.unit.domain.Unit;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class AssignmentService {
  private final AssignmentRepository assignmentRepository;
  private final UserAuthenticationHolder holder;
  private final SubjectService subjectService;
  private final UnitService unitService;
  private final AuthorizationService authorizationService;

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
    authorizationService.requireWriteAccess(assignment);
    
    // Unit 조회 (required)
    Unit unit = unitService.getUnitById(unitId);
    authorizationService.requireReadAccess(unit);
    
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
    authorizationService.requireWriteAccess(assignment);
    
    this.deleteById(assignmentId);
  }

  public GetAllAssignmentsRes getAllAssignmentsBySubjectId(Long subjectId, GetAllAssignmentsReq req) {
    Subject subject = getSubjectById(subjectId);
    authorizationService.requireReadAccess(subject);
    
    Pageable pageable = createPageable(req);
    Page<Assignment> assignmentPage = assignmentRepository.findAllBySubject(subject, pageable);
    
    return GetAllAssignmentsRes.from(assignmentPage);
  }

  public GetAssignmentRes getAssignment(Long assignmentId) {
    Assignment assignment = getAssignmentById(assignmentId);
    authorizationService.requireReadAccess(assignment);
    
    return new GetAssignmentRes(assignment);
  }

  public CreateAssignmentResponse createAssignment(CreateAssignmentReq req) {
    User user = holder.current();

    // Subject 조회
    Subject subject = getSubjectById(req.subjectId());
    authorizationService.requireReadAccess(subject);

    // Unit 조회 (required)
    Unit unit = unitService.getUnitById(req.unitId());
    authorizationService.requireReadAccess(unit);
    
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
    
    Optional<Subject> subjectOpt = subjectService.findById(subjectId);
    if(subjectOpt.isEmpty()) throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND);
    
    return subjectOpt.get();
  }
  
  private void validateUnitBelongsToSubject(Unit unit, Subject subject) {
    if (!unit.getSubject().getId().equals(subject.getId())) {
      throw AssignmentException.of(AssignmentStatusCode.ASSIGNMENT_NOT_FOUND); // 적절한 상태 코드로 변경 필요
    }
  }
  
  private Pageable createPageable(GetAllAssignmentsReq req) {
    Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
    return PageRequest.of(req.page(), req.size(), sort);
  }
  
}