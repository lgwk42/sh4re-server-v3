package com.process.sh4re.domain.unit.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.legacy.CreateTestCaseData;
import com.process.sh4re.domain.assignment.application.data.legacy.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.application.data.legacy.FixTestCaseData;
import com.process.sh4re.domain.assignment.application.usecase.legacy.CreateTestCaseUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.DeleteTestCaseUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FixTestCaseUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.CreateTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.DeleteTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FixTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.CreateTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.DeleteTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.FixTestCaseDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import com.process.sh4re.domain.unit.application.data.FixUnitData;
import com.process.sh4re.domain.unit.application.usecase.CreateUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.DeleteUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.FindUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.FixUnitUseCase;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto.Response;
import com.process.sh4re.domain.unit.presentation.dto.FixUnitDto;
import com.process.sh4re.domain.unit.presentation.mapper.CreateUnitDtoMapper;
import com.process.sh4re.domain.unit.presentation.mapper.FixUnitDtoMapper;
import com.process.sh4re.domain.unit.vo.UnitVo;
import com.process.sh4re.domain.unit.vo.UnitsVo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/units")
@RequiredArgsConstructor
public class UnitController {
    private final CreateUnitUseCase createUnitUseCase;
    private final FixUnitUseCase fixUnitUseCase;
    private final DeleteUnitUseCase deleteUnitUseCase;
    private final FindUnitUseCase findUnitUseCase;

    private final CreateTestCaseUseCase createTestCaseUseCase;
    private final FixTestCaseUseCase fixTestCaseUseCase;
    private final DeleteTestCaseUseCase deleteTestCaseUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<Response>> createUnit(
            @Valid @RequestBody CreateUnitDto.Request request
    ) {
        CreateUnitData.Command command = request.toCommand();
        CreateUnitData.Result result = createUnitUseCase.createUnit(command);
        CreateUnitDto.Response response = CreateUnitDtoMapper.toResponse(result);

        return ApiResponse.success(response, "소단원 생성을 성공했습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<FixUnitDto.Response>> fixUnit(
            @PathVariable Long id,
            @Valid @RequestBody FixUnitDto.Request request
    ) {
        FixUnitData.Command command = request.toCommand();
        FixUnitData.Result result = fixUnitUseCase.fixUnit(id, command);
        FixUnitDto.Response response = FixUnitDtoMapper.toResponse(result);

        return ApiResponse.success(response, "소단원 수정을 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUnit(
            @PathVariable Long id
    ) {
        deleteUnitUseCase.deleteUnit(id);

        return ApiResponse.success("소단원 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<UnitsVo>> findAllUnits() {
        UnitsVo units = findUnitUseCase.findAllUnits();

        return ApiResponse.success(units, "소단원 조회를 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UnitVo>> findUnit(
            @PathVariable Long id
    ) {
        UnitVo unit = findUnitUseCase.findUnit(id);

        return ApiResponse.success(unit, "소단원 조회를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/testcases")
    public ResponseEntity<ApiResponse<CreateTestCaseDto.Response>> createTestCase(
            @PathVariable Long id
    ) {
        CreateTestCaseData.Result result = createTestCaseUseCase.createTestCase(id);
        CreateTestCaseDto.Response response = CreateTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 생성되었습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/{assignmentId}/testcase/{testcaseId}")
    public ResponseEntity<ApiResponse<FixTestCaseDto.Response>> fixTestCase(
            @JsonProperty("assignment_id") @PathVariable Long assignmentsId,
            @JsonProperty("testcase_id") @PathVariable Long testcaseId
    ) {
        FixTestCaseData.Result result = fixTestCaseUseCase.fixTestCase(assignmentsId, testcaseId);
        FixTestCaseDto.Response response = FixTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 수정되었습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{assignmentId}/testcase/{testcaseId}")
    public ResponseEntity<ApiResponse<DeleteTestCaseDto.Response>> deleteTestCase(
            @JsonProperty("assignment_id") @PathVariable Long assignmentsId,
            @JsonProperty("testcase_id") @PathVariable Long testcaseId
    ) {
        DeleteTestCaseData.Result result = deleteTestCaseUseCase.deleteTestCase(assignmentsId, testcaseId);
        DeleteTestCaseDto.Response response = DeleteTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 삭제되었습니다.", HttpStatus.OK);
    }
}