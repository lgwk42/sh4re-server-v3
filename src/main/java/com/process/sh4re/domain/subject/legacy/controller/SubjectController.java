//package com.process.sh4re.domain.subject.legacy.controller;
//
//import com.process.sh4re.domain.subject.legacy.dto.*;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PatchMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.process.sh4re.global.dto.ApiResponse;
//import com.process.sh4re.domain.subject.legacy.usecase.SubjectUseCase;
//
//import java.net.URI;
//
//@RestController
//@RequestMapping("/api/v1/subjects")
//@RequiredArgsConstructor
//public class SubjectController {
//    private final SubjectUseCase subjectUseCase;
//
//    @GetMapping
//    public ResponseEntity<ApiResponse<GetAllSubjectsResponse>> getAllSubjects() {
//        GetAllSubjectsResponse response = subjectUseCase.getAllSubjects();
//        return ResponseEntity.ok(ApiResponse.success(response));
//    }
//
//    @PostMapping
//    public ResponseEntity<ApiResponse<CreateSubjectResponse>> createSubject(@Valid @RequestBody CreateSubjectRequest request) {
//        CreateSubjectResponse response = subjectUseCase.createSubject(request);
//        return ResponseEntity.created(URI.create("/api/v1/subjects/" + response.id()))
//                .body(ApiResponse.success(response));
//    }
//
//    @PatchMapping
//    public ResponseEntity<ApiResponse<Void>> updateSubject(@Valid @RequestBody UpdateSubjectRequest request) {
//        subjectUseCase.updateSubject(request);
//        return ResponseEntity.ok(ApiResponse.success(null));
//    }
//
//    @DeleteMapping
//    public ResponseEntity<ApiResponse<Void>> deleteSubject(@Valid @RequestBody DeleteSubjectRequest request) {
//        subjectUseCase.deleteSubject(request);
//        return ResponseEntity.ok(ApiResponse.success(null));
//    }
//}