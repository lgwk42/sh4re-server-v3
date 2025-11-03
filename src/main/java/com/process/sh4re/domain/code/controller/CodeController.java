package com.process.sh4re.domain.code.controller;

import com.process.sh4re.domain.code.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.code.usecase.CodeUseCase;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class CodeController {
    private final CodeUseCase codeUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetAllCodesResponse>> getAllCodes(
            @Valid @ModelAttribute GetAllCodesRequest request
    ) {
        GetAllCodesResponse response = codeUseCase.getAllCodes(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{codeId}")
    public ResponseEntity<ApiResponse<GetCodeResponse>> getCode(@PathVariable Long codeId) {
        GetCodeResponse response = codeUseCase.getCode(codeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCodeResponse>> createCode(@Valid @RequestBody CreateCodeRequest request) {
        CreateCodeResponse response = codeUseCase.createCode(request);
        return ResponseEntity.created(URI.create("/api/v1/codes/" + response.id()))
                .body(ApiResponse.success(response));
    }

    @PatchMapping("/{codeId}")
    public ResponseEntity<ApiResponse<Void>> updateCode(@PathVariable Long codeId, @Valid @RequestBody UpdateCodeRequest request) {
        codeUseCase.updateCode(codeId, request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @DeleteMapping("/{codeId}")
    public ResponseEntity<ApiResponse<Void>> deleteCode(@PathVariable Long codeId) {
        codeUseCase.deleteCode(codeId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/{codeId}/like")
    public ResponseEntity<ApiResponse<ToggleLikeResponse>> toggleLike(@PathVariable Long codeId) {
        ToggleLikeResponse response = codeUseCase.toggleLike(codeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}