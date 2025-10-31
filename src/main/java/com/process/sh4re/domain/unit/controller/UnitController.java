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
import com.process.sh4re.common.ApiResponse;
import com.process.sh4re.dto.unit.CreateUnitResponse;
import com.process.sh4re.dto.unit.createUnit.CreateUnitReq;
import com.process.sh4re.dto.unit.deleteUnit.DeleteUnitReq;
import com.process.sh4re.dto.unit.getAllUnits.GetAllUnitsRes;
import com.process.sh4re.dto.unit.getUnit.GetUnitRes;
import com.process.sh4re.dto.unit.updateUnit.UpdateUnitReq;
import com.process.sh4re.domain.unit.usecase.UnitService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/units")
@RequiredArgsConstructor
public class UnitController {
  private final UnitService unitService;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllUnitsRes>> getAllUnitsBySubjectId(@RequestParam(required = true) Long subjectId) {
    GetAllUnitsRes response = unitService.getAllUnitsBySubjectId(subjectId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<GetUnitRes>> getUnit(@PathVariable Long id) {
    GetUnitRes response = unitService.getUnit(id);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateUnitResponse>> createUnit(@Valid @RequestBody CreateUnitReq req) {
    CreateUnitResponse response = unitService.createUnit(req);
    return ResponseEntity.created(URI.create("/api/v1/units/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping
  public ResponseEntity<ApiResponse<Void>> updateUnit(@Valid @RequestBody UpdateUnitReq req) {
    unitService.updateUnit(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping
  public ResponseEntity<ApiResponse<Void>> deleteUnit(@Valid @RequestBody DeleteUnitReq req) {
    unitService.deleteUnit(req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}