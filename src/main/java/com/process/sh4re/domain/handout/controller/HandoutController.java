package com.process.sh4re.domain.handout.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.common.ApiResponse;
import com.process.sh4re.dto.handout.CreateHandoutResponse;
import com.process.sh4re.dto.handout.createHandout.CreateHandoutReq;
import com.process.sh4re.dto.handout.getAllHandouts.GetAllHandoutsReq;
import com.process.sh4re.dto.handout.getAllHandouts.GetAllHandoutsRes;
import com.process.sh4re.dto.handout.getHandout.GetHandoutRes;
import com.process.sh4re.dto.handout.updateHandout.UpdateHandoutReq;
import com.process.sh4re.domain.handout.usecase.HandoutService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/handouts")
@RequiredArgsConstructor
@Validated
public class HandoutController {
  private final HandoutService handoutService;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllHandoutsRes>> getAllHandouts(
      @NotNull(message = "과목 ID는 필수 입력 값입니다.") @RequestParam Long subjectId,
      @Valid @ModelAttribute GetAllHandoutsReq req
  ) {
    GetAllHandoutsRes response = handoutService.getAllHandouts(subjectId, req);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{handoutId}")
  public ResponseEntity<ApiResponse<GetHandoutRes>> getHandout(@PathVariable Long handoutId) {
    GetHandoutRes response = handoutService.getHandout(handoutId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateHandoutResponse>> createHandout(@Valid @RequestBody CreateHandoutReq req) {
    CreateHandoutResponse response = handoutService.createHandout(req);
    return ResponseEntity.created(URI.create("/api/v1/handouts/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping("/{handoutId}")
  public ResponseEntity<ApiResponse<Void>> updateHandout(@PathVariable Long handoutId, @Valid @RequestBody UpdateHandoutReq req) {
    handoutService.updateHandout(handoutId, req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping("/{handoutId}")
  public ResponseEntity<ApiResponse<Void>> deleteHandout(@PathVariable Long handoutId) {
    handoutService.deleteHandout(handoutId);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}