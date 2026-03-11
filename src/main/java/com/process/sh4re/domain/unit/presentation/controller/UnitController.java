package com.process.sh4re.domain.unit.presentation.controller;

import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import com.process.sh4re.domain.unit.application.data.FixUnitData;
import com.process.sh4re.domain.unit.application.usecase.CreateUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.DeleteUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.FindUnitUseCase;
import com.process.sh4re.domain.unit.application.usecase.FixUnitUseCase;
import com.process.sh4re.domain.unit.presentation.docs.controller.UnitControllerDocument;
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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/units")
@RequiredArgsConstructor
public class UnitController implements UnitControllerDocument {
    private final CreateUnitUseCase createUnitUseCase;
    private final FixUnitUseCase fixUnitUseCase;
    private final DeleteUnitUseCase deleteUnitUseCase;
    private final FindUnitUseCase findUnitUseCase;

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
}
