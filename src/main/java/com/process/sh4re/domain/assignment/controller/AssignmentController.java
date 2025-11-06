package com.process.sh4re.domain.assignment.controller;

import com.process.sh4re.domain.assignment.domain.Assignment;
import com.process.sh4re.domain.assignment.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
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
import com.process.sh4re.domain.assignment.usecase.AssignmentUseCase;

import java.net.URI;
import java.time.LocalDate;
import java.util.Date;
import java.util.Map;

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
        Page<Assignment> response = assignmentUseCase.getAllAssignmentsBySubjectId(subjectId, req);
        return ResponseEntity.ok(ApiResponse.success(GetAllAssignmentsResponse.from(response)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetAssignmentResponse>> getAssignment(
            @PathVariable Long id,
            @RequestParam LocalDate deadline
    ) {
        Map<Assignment, LocalDate> response = assignmentUseCase.getAssignment(id, deadline);
        return ResponseEntity.ok(ApiResponse.success(GetAssignmentResponse.from(response)));
    }

    // here
    @PostMapping
    public ResponseEntity<ApiResponse<CreateAssignmentResponse>> createAssignment(@Valid @RequestBody CreateAssignmentRequest request) {
        CreateAssignmentResponse response = assignmentUseCase.createAssignment(request);
        return ResponseEntity.created(URI.create("/api/v1/assignments/" + response.id()))
                .body(ApiResponse.success(response));
    }

    @PatchMapping
    public ResponseEntity<ApiResponse<Void>> updateAssignment(@Valid @RequestBody UpdateAssignmentRequest request) {
        assignmentUseCase.updateAssignment(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAssignment(@Valid @RequestBody DeleteAssignmentRequest request) {
        assignmentUseCase.deleteAssignment(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}