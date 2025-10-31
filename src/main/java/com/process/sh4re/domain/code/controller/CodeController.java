package com.process.sh4re.domain.code.controller;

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
import com.process.sh4re.domain.code.dto.CreateCodeResponse;
import com.process.sh4re.domain.code.dto.CreateCodeReq;
import com.process.sh4re.domain.code.dto.GetAllCodesRequest;
import com.process.sh4re.domain.code.dto.GetAllCodesResponse;
import com.process.sh4re.domain.code.dto.GetCodeResponse;
import com.process.sh4re.domain.code.dto.ToggleLikeRes;
import com.process.sh4re.domain.code.dto.UpdateCodeReq;
import com.process.sh4re.domain.code.usecase.CodeUseCase;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class CodeController {
  private final CodeUseCase codeUseCase;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllCodesResponse>> getAllCodes(
      @Valid @ModelAttribute GetAllCodesRequest req
  ) {
    GetAllCodesResponse response = codeUseCase.getAllCodes(req);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{codeId}")
  public ResponseEntity<ApiResponse<GetCodeResponse>> getCode(@PathVariable Long codeId) {
    GetCodeResponse response = codeUseCase.getCode(codeId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateCodeResponse>> createCode(@Valid @RequestBody CreateCodeReq req) {
    CreateCodeResponse response = codeUseCase.createCode(req);
    return ResponseEntity.created(URI.create("/api/v1/codes/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping("/{codeId}")
  public ResponseEntity<ApiResponse<Void>> updateCode(@PathVariable Long codeId, @Valid @RequestBody UpdateCodeReq req) {
    codeUseCase.updateCode(codeId, req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping("/{codeId}")
  public ResponseEntity<ApiResponse<Void>> deleteCode(@PathVariable Long codeId) {
    codeUseCase.deleteCode(codeId);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @PostMapping("/{codeId}/like")
  public ResponseEntity<ApiResponse<ToggleLikeRes>> toggleLike(@PathVariable Long codeId) {
    ToggleLikeRes response = codeUseCase.toggleLike(codeId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }
}