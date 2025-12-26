//package com.process.sh4re.domain.handout.legacy.controller;
//
//import com.process.sh4re.domain.handout.dto.*;
//import com.process.sh4re.domain.handout.legacy.dto.*;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PatchMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.process.sh4re.global.dto.ApiResponse;
//import com.process.sh4re.domain.handout.legacy.usecase.HandoutUseCase;
//
//@RestController
//@RequestMapping("/api/handouts")
//@RequiredArgsConstructor
//@Validated
//public class HandoutController {
//    // 관련함수 호출
//    private final HandoutUseCase handoutUseCase;
//
//    // 과제 제출 생성
//    @PostMapping
//    public ResponseEntity<ApiResponse<CreateHandoutResponse>> createHandout(
//            @Valid @RequestBody CreateHandoutRequest request
//    ) {
////        Handout handout = handoutUseCase.createHandout(request);
////        return ResponseEntity.created(URI.create("/api/v1/handouts/" + handout.getHandOutId()))
////                .body(ApiResponse.success(
////                        CreateHandoutResponse.from(handout),
////                        "수업자료 생성을 성공했습니다.",
////                        HttpStatus.CREATED
////                ));
//        return null;
//    }
//
//    // 과제 제출 수정
//    @PatchMapping("/{id}")
//    public ResponseEntity<ApiResponse<UpdateHandoutResponse>> updateHandout(
//            @PathVariable Long id, @Valid @RequestBody UpdateHandoutRequest request
//    ) {
////        Handout handout = handoutUseCase.updateHandout(id, request);
////        return ResponseEntity.ok(ApiResponse.success(
////                UpdateHandoutResponse.from(handout),
////                "수업자료 수정을 성공했습니다.",
////                HttpStatus.OK
////        ));
//        return null;
//    }
//
//    // 전체 과제 제출 조회
//    @GetMapping
//    public ResponseEntity<ApiResponse<GetAllHandoutsResponse>> getAllHandouts(
//            @Valid @ModelAttribute GetAllHandoutsRequest request
//    ) {
////        Map<List<Handout>, Integer> response = handoutUseCase.getAllHandouts(request);
////        return ResponseEntity.ok(ApiResponse.success(
////                GetAllHandoutsResponse.from(response),
////                "수업자료 목록 조회를 성공했습니다.",
////                HttpStatus.OK
////        ));
//        return null;
//    }
//
//    // 과제 제출 조회 - id
//    @GetMapping("/{id}")
//    public ResponseEntity<ApiResponse<HandoutInfoResponse>> getHandout(@PathVariable Long id) {
////        Handout handout = handoutUseCase.getHandout(id);
////        return ResponseEntity.ok(ApiResponse.success(
////                HandoutInfoResponse.from(handout),
////                "수업자료 상세 조회를 성공했습니다.",
////                HttpStatus.OK
////        ));
//        return null;
//    }
//
//    // 과제 제출 취소
//    @DeleteMapping("/{id}")
//    public ResponseEntity<ApiResponse<Void>> deleteHandout(@PathVariable Long id) {
////        handoutUseCase.deleteHandout(id);
////        return ResponseEntity.ok(ApiResponse.success(
////                "수업자료 삭제를 성공했습니다.",
////                HttpStatus.OK
////        ));
//        return null;
//    }
//}