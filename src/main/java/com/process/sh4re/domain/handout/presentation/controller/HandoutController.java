package com.process.sh4re.domain.handout.presentation.controller;

import com.process.sh4re.domain.handout.application.data.*;
import com.process.sh4re.domain.handout.application.usecase.*;
import com.process.sh4re.domain.handout.presentation.dto.*;
import com.process.sh4re.domain.handout.presentation.mapper.*;
import com.process.sh4re.global.exception.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/handouts")
@RequiredArgsConstructor
public class HandoutController {
    private final CreateHandoutUseCase createHandoutUseCase;
    private final UpdateHandoutUseCase updateHandoutUseCase;
    private final GetHandoutsListUseCase getHandoutsListUseCase;
    private final GetHandoutDetailUseCase getHandoutDetailUseCase;
    private final DeleteHandoutUseCase deleteHandoutUseCase;
    private final CreateHandoutDtoMapper createHandoutDtoMapper;
    private final UpdateHandoutDtoMapper updateHandoutDtoMapper;
    private final GetHandoutsListDtoMapper getHandoutsListDtoMapper;
    private final GetHandoutDetailDtoMapper getHandoutDetailDtoMapper;
    private final DeleteHandoutDtoMapper deleteHandoutDtoMapper;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateHandoutDto.Response>> createHandout(
            @Valid @RequestBody CreateHandoutDto.Request request) {

        CreateHandoutData.Command command = request.toCommand();
        CreateHandoutData.Result result = createHandoutUseCase.createHandout(command);
        CreateHandoutDto.Response response = createHandoutDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/handouts/" + result.id()))
                .body(ApiResponse.success(response, "수업자료를 성공적으로 생성했습니다.", HttpStatus.CREATED));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateHandoutDto.Response>> updateHandout(
            @PathVariable Long id,
            @Valid @RequestBody UpdateHandoutDto.Request request) {

        UpdateHandoutData.Command command = request.toCommand(id);
        UpdateHandoutData.Result result = updateHandoutUseCase.updateHandout(command);
        UpdateHandoutDto.Response response = updateHandoutDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "수업자료를 성공적으로 수정했습니다.", HttpStatus.OK));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<GetHandoutsListDto.Response>> getHandoutsList(
            @RequestParam(name = "subject_id") Long subjectId,
            @RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
            @RequestParam(name = "size", required = false, defaultValue = "10") Integer size) {

        GetHandoutsListData.Command command = GetHandoutsListData.Command.builder()
                .subjectId(subjectId)
                .page(page)
                .size(size)
                .build();
        
        GetHandoutsListData.Result result = getHandoutsListUseCase.getHandoutsList(command);
        GetHandoutsListDto.Response response = getHandoutsListDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "수업자료 목록을 성공적으로 조회했습니다.", HttpStatus.OK));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetHandoutDetailDto.Response>> getHandoutDetail(
            @PathVariable Long id) {

        GetHandoutDetailData.Command command = GetHandoutDetailData.Command.from(id);
        GetHandoutDetailData.Result result = getHandoutDetailUseCase.getHandoutDetail(command);
        GetHandoutDetailDto.Response response = getHandoutDetailDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "수업자료 상세 조회를 성공했습니다.", HttpStatus.OK));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteHandoutDto.Response>> deleteHandout(
            @PathVariable Long id) {

        DeleteHandoutData.Command command = DeleteHandoutData.Command.from(id);
        DeleteHandoutData.Result result = deleteHandoutUseCase.deleteHandout(command);
        DeleteHandoutDto.Response response = deleteHandoutDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "수업자료 삭제를 성공했습니다.", HttpStatus.OK));
    }
}
