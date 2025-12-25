package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.data.CreateCodeData;
import com.process.sh4re.domain.code.application.data.UpdateCodeData;
import com.process.sh4re.domain.code.application.usecase.CreateCodeUseCase;
import com.process.sh4re.domain.code.application.usecase.UpdateCodeUseCase;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
import com.process.sh4re.domain.code.presentation.dto.UpdateCodeDto;
import com.process.sh4re.domain.code.presentation.mapper.CreateCodeDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.UpdateCodeDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/codes")
@RequiredArgsConstructor
public class CodeController {

    private final CreateCodeUseCase createCodeUseCase;
    private final UpdateCodeUseCase updateCodeUseCase;
    private final CreateCodeDtoMapper createCodeMapper;
    private final UpdateCodeDtoMapper updateCodeDtoMapper;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCodeDto.Response>> createCode(@Valid @RequestBody CreateCodeDto.Request request) {

        CreateCodeData.CreateCodeCommand command = request.toCommand();

        CreateCodeData.CreateCodeResult result = createCodeUseCase.CreateCode(command);

        CreateCodeDto.Response response = createCodeMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/codes/" + result.codeId()))
                .body(ApiResponse.success(response, "코드 등록을 성공했습니다.", HttpStatus.CREATED));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateCodeDto.Response>> updateCode(@PathVariable Long id, @Valid @RequestBody UpdateCodeDto.Request request) {

        UpdateCodeData.UpdateCodeCommand command = new UpdateCodeData.UpdateCodeCommand(id, request.title(), request.language(), request.description(), request.code());

        UpdateCodeData.UpdateCodeResult result = updateCodeUseCase.updateCode(command);

        UpdateCodeDto.Response response = updateCodeDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "코드 수정을 성공했습니다.", HttpStatus.OK));
    }
}
