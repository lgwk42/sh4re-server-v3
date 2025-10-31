package com.process.sh4re.domain.unit.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.unit.dto.CreateUnitResponse;
import com.process.sh4re.domain.unit.dto.CreateUnitReq;
import com.process.sh4re.domain.unit.dto.DeleteUnitReq;
import com.process.sh4re.domain.unit.dto.GetAllUnitsRes;
import com.process.sh4re.domain.unit.dto.GetUnitRes;
import com.process.sh4re.domain.unit.dto.UpdateUnitReq;
import com.process.sh4re.domain.unit.usecase.UnitUseCase;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/units")
@RequiredArgsConstructor
public class UnitController {
  private final UnitUseCase unitUseCase;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllUnitsRes>> getAllUnitsBySubjectId(@RequestParam(required = true) Long subjectId) {
    GetAllUnitsRes response = unitUseCase.getAllUnitsBySubjectId(subjectId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<GetUnitRes>> getUnit(@PathVariable Long id) {
    GetUnitRes response = unitUseCase.getUnit(id);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateUnitResponse>> createUnit(@Valid @RequestBody CreateUnitReq req) {
    CreateUnitResponse response = unitUseCase.createUnit(req);
    return ResponseEntity.created(URI.create("/api/v1/units/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping
  public ResponseEntity<ApiResponse<Void>> updateUnit(@Valid @RequestBody UpdateUnitReq req) {
    unitUseCase.updateUnit(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping
  public ResponseEntity<ApiResponse<Void>> deleteUnit(@Valid @RequestBody DeleteUnitReq req) {
    unitUseCase.deleteUnit(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}