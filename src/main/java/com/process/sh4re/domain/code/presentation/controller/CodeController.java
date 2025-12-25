package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.dto.CreateCodeCommand;
import com.process.sh4re.domain.code.application.usecase.CreateCodeUseCase;
import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.code.presentation.dto.CreateCodeDto;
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
@RequestMapping("/api/codes")
@RequiredArgsConstructor
public class CodeController {

    private final CreateCodeUseCase createCodeUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCodeDto.Response>> createCode(@Valid @RequestBody CreateCodeDto.Request request) {

        CreateCodeCommand command = new CreateCodeCommand(request.title(), request.language(), request.description(), request.code(), request.subjectId());

        Code createdCode = createCodeUseCase.CreateCode(command);

        CreateCodeDto.Response response = new CreateCodeDto.Response("코드 등록을 성공했습니다.");

        return ResponseEntity
                .created(URI.create("/api/codes/" + createdCode.getCodeId()))
                .body(ApiResponse.success(response.message(), HttpStatus.CREATED));

    }
}
