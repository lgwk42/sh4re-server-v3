package com.process.sh4re.domain.assignment.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.assignment.dto.CreateAssignmentResponse;
import com.process.sh4re.domain.assignment.dto.CreateAssignmentReq;
import com.process.sh4re.domain.assignment.dto.DeleteAssignmentReq;
import com.process.sh4re.domain.assignment.dto.GetAllAssignmentsRequest;
import com.process.sh4re.domain.assignment.dto.GetAllAssignmentsResponse;
import com.process.sh4re.domain.assignment.dto.GetAssignmentRes;
import com.process.sh4re.domain.assignment.dto.UpdateAssignmentReq;
import com.process.sh4re.domain.assignment.usecase.AssignmentUseCase;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/assignments")
@RequiredArgsConstructor
public class AssignmentController {
  private final AssignmentUseCase assignmentUseCase;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllAssignmentsResponse>> getAllAssignmentsBySubjectId(
      @RequestParam Long subjectId,
      @Valid @ModelAttribute GetAllAssignmentsRequest req
  ) {
    GetAllAssignmentsResponse response = assignmentUseCase.getAllAssignmentsBySubjectId(subjectId, req);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<GetAssignmentRes>> getAssignment(@PathVariable Long id) {
    GetAssignmentRes response = assignmentUseCase.getAssignment(id);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateAssignmentResponse>> createAssignment(@Valid @RequestBody CreateAssignmentReq req) {
    CreateAssignmentResponse response = assignmentUseCase.createAssignment(req);
    return ResponseEntity.created(URI.create("/api/v1/assignments/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping
  public ResponseEntity<ApiResponse<Void>> updateAssignment(@Valid @RequestBody UpdateAssignmentReq req) {
    assignmentUseCase.updateAssignment(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping
  public ResponseEntity<ApiResponse<Void>> deleteAssignment(@Valid @RequestBody DeleteAssignmentReq req) {
    assignmentUseCase.deleteAssignment(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}