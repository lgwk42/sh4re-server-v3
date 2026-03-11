package com.process.sh4re.domain.handout.presentation.controller;

import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.handout.application.data.CreateHandoutFilePresignData;
import com.process.sh4re.domain.handout.application.data.GetHandoutFileAccessData;
import com.process.sh4re.domain.handout.application.usecase.CreateHandoutFilePresignUseCase;
import com.process.sh4re.domain.handout.application.usecase.GetHandoutFileAccessUseCase;
import com.process.sh4re.domain.handout.presentation.docs.controller.HandoutFileControllerDocument;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutFilePresignDto;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutFileAccessDto;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutFileAccessDto.Response;
import com.process.sh4re.domain.handout.presentation.mapper.CreateHandoutFilePresignDtoMapper;
import com.process.sh4re.domain.handout.presentation.mapper.GetHandoutFileAccessDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/handouts/files")
@RequiredArgsConstructor
public class HandoutFileController implements HandoutFileControllerDocument {
    private final CreateHandoutFilePresignUseCase createHandoutFilePresignUseCase;
    private final GetHandoutFileAccessUseCase getHandoutFileAccessUseCase;
    private final CreateHandoutFilePresignDtoMapper createHandoutFilePresignDtoMapper;
    private final GetHandoutFileAccessDtoMapper getHandoutFileAccessDtoMapper;

    @PostMapping("/presign")
    public ResponseEntity<ApiResponse<CreateHandoutFilePresignDto.Response>> createPresignedUrl(
            @Valid @RequestBody CreateHandoutFilePresignDto.Request request) {

        CreateHandoutFilePresignData.Command command = request.toCommand();
        CreateHandoutFilePresignData.Result result = createHandoutFilePresignUseCase.createPresignedUrl(command);
        CreateHandoutFilePresignDto.Response response = createHandoutFilePresignDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일 업로드 URL을 성공적으로 발급했습니다.", HttpStatus.CREATED);
    }

    @GetMapping("/{id}/access")
    public ResponseEntity<ApiResponse<Response>> getFileAccessUrl(
            @PathVariable Long id) {

        GetHandoutFileAccessData.Command command = GetHandoutFileAccessData.Command.from(id);
        GetHandoutFileAccessData.Result result = getHandoutFileAccessUseCase.getFileAccessUrl(command);
        GetHandoutFileAccessDto.Response response = getHandoutFileAccessDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일 조회 URL을 성공적으로 발급했습니다.", HttpStatus.OK);
    }
}
