package com.process.sh4re.domain.subject.usecase;

import java.util.List;
import java.util.Optional;

import com.process.sh4re.domain.classplacement.usecase.ClassPlacementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.common.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.dto.subject.createSubject.CreateSubjectReq;
import com.process.sh4re.dto.subject.CreateSubjectResponse;
import com.process.sh4re.dto.subject.deleteSubject.DeleteSubjectReq;
import com.process.sh4re.dto.subject.getAllSubjects.GetAllSubjectsRes;
import com.process.sh4re.dto.subject.updateSubject.UpdateSubjectReq;
import com.process.sh4re.exception.status_code.AuthStatusCode;
import com.process.sh4re.exception.status_code.ClassPlacementStatusCode;
import com.process.sh4re.exception.status_code.SubjectStatusCode;
import com.process.sh4re.exception.exception.AuthException;
import com.process.sh4re.exception.exception.ClassPlacementException;
import com.process.sh4re.exception.exception.SubjectException;
import com.process.sh4re.domain.subject.repository.SubjectRepository;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class SubjectService {
  private final SubjectRepository subjectRepository;
  private final UserAuthenticationHolder holder;
  private final ClassPlacementService classPlacementService;

  public Subject save(Subject subject) {
    return subjectRepository.save(subject);
  }

  public Optional<Subject> findById(Long id) {
    return subjectRepository.findById(id);
  }


  public void deleteById(Long id) {
    subjectRepository.deleteById(id);
  }

  public GetAllSubjectsRes getAllSubjects() {
    User user = holder.current();
    Optional<ClassPlacement> classPlacementOpt = classPlacementService.findLatestClassPlacementByUserId(user.getId());
    if (classPlacementOpt.isEmpty()) throw ClassPlacementException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
    ClassPlacement classPlacement = classPlacementOpt.get();
    List<Subject> subjects = subjectRepository
        .findAllByGradeAndClassNumberAndSchoolYear(
            classPlacement.getGrade(),
            classPlacement.getClassNumber(),
            classPlacement.getSchoolYear()
        );
    return new GetAllSubjectsRes(subjects);
  }

  public CreateSubjectResponse createSubject(CreateSubjectReq req) {
    User user = holder.current();
    Subject newSubject = req.toEntity(user.getId());
    this.save(newSubject);
    return new CreateSubjectResponse(newSubject.getId());
  }

  public void updateSubject(UpdateSubjectReq req) {
    Subject subject = getSubjectById(req.id());
    // 권한 검사는 호출하는 쪽에서 처리
    Subject newSubject = req.toEntity(subject);
    this.save(newSubject);
  }

  public void deleteSubject(DeleteSubjectReq req) {
    User user = holder.current();
    Optional<Subject> subjectOpt = this.findById(req.id());
    if(subjectOpt.isEmpty()) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
    Subject subject = subjectOpt.get();
    if(!subject.getAuthorId().equals(user.getId())) throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
    this.deleteById(req.id());
  }

  private Subject getSubjectById(Long subjectId) {
    if(subjectId == null) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
    
    Optional<Subject> subjectOpt = this.findById(subjectId);
    if(subjectOpt.isEmpty()) throw SubjectException.of(SubjectStatusCode.SUBJECT_NOT_FOUND);
    
    return subjectOpt.get();
  }
}
