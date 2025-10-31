package com.process.sh4re.domain.subject.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.subject.dto.CreateSubjectResponse;
import com.process.sh4re.domain.subject.dto.CreateSubjectReq;
import com.process.sh4re.domain.subject.dto.DeleteSubjectReq;
import com.process.sh4re.domain.subject.dto.GetAllSubjectsRes;
import com.process.sh4re.domain.subject.dto.UpdateSubjectReq;
import com.process.sh4re.domain.subject.usecase.SubjectService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/subjects")
@RequiredArgsConstructor
public class SubjectController {
  private final SubjectService subjectService;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllSubjectsRes>> getAllSubjects() {
    GetAllSubjectsRes response = subjectService.getAllSubjects();
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateSubjectResponse>> createSubject(@Valid @RequestBody CreateSubjectReq req) {
    CreateSubjectResponse response = subjectService.createSubject(req);
    return ResponseEntity.created(URI.create("/api/v1/subjects/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping
  public ResponseEntity<ApiResponse<Void>> updateSubject(@Valid @RequestBody UpdateSubjectReq req) {
    subjectService.updateSubject(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping
  public ResponseEntity<ApiResponse<Void>> deleteSubject(@Valid @RequestBody DeleteSubjectReq req) {
    subjectService.deleteSubject(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}