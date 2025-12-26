package com.process.sh4re.domain.unit.presentation;

import com.process.sh4re.domain.unit.application.data.CreateUnitData;
import com.process.sh4re.domain.unit.application.usecase.CreateUnitUseCase;
import com.process.sh4re.domain.unit.presentation.dto.CreateUnitDto;
import com.process.sh4re.domain.unit.presentation.mapper.CreateUnitDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/units")
@RequiredArgsConstructor
public class UnitController {
    private final CreateUnitUseCase createUnitUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateUnitDto.Response>> createUnit(
            @Valid @RequestBody CreateUnitDto.Request request
    ) {
        CreateUnitData.Command command = request.toCommand();
        CreateUnitData.Result result = createUnitUseCase.createUnit(command);
        CreateUnitDto.Response response = CreateUnitDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/units"))
                .body(ApiResponse.success(response, "소단원 생성을 성공했습니다.", HttpStatus.CREATED)
        );
    }
}