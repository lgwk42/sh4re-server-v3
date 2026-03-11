package com.process.sh4re.domain.handout.presentation.controller;

import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.handout.application.data.CreateHandoutData;
import com.process.sh4re.domain.handout.application.data.DeleteHandoutData;
import com.process.sh4re.domain.handout.application.data.GetHandoutDetailData;
import com.process.sh4re.domain.handout.application.data.GetHandoutsListData;
import com.process.sh4re.domain.handout.application.data.UpdateHandoutData;
import com.process.sh4re.domain.handout.application.usecase.CreateHandoutUseCase;
import com.process.sh4re.domain.handout.application.usecase.DeleteHandoutUseCase;
import com.process.sh4re.domain.handout.application.usecase.GetHandoutDetailUseCase;
import com.process.sh4re.domain.handout.application.usecase.GetHandoutsListUseCase;
import com.process.sh4re.domain.handout.application.usecase.UpdateHandoutUseCase;
import com.process.sh4re.domain.handout.presentation.docs.controller.HandoutControllerDocument;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutDto;
import com.process.sh4re.domain.handout.presentation.dto.DeleteHandoutDto;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutDetailDto;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutsListDto;
import com.process.sh4re.domain.handout.presentation.dto.UpdateHandoutDto;
import com.process.sh4re.domain.handout.presentation.dto.UpdateHandoutDto.Response;
import com.process.sh4re.domain.handout.presentation.mapper.CreateHandoutDtoMapper;
import com.process.sh4re.domain.handout.presentation.mapper.DeleteHandoutDtoMapper;
import com.process.sh4re.domain.handout.presentation.mapper.GetHandoutDetailDtoMapper;
import com.process.sh4re.domain.handout.presentation.mapper.GetHandoutsListDtoMapper;
import com.process.sh4re.domain.handout.presentation.mapper.UpdateHandoutDtoMapper;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/handouts")
@RequiredArgsConstructor
public class HandoutController implements HandoutControllerDocument {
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

        return ApiResponse.success(response, "수업자료를 성공적으로 생성했습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Response>> updateHandout(
            @PathVariable Long id,
            @Valid @RequestBody UpdateHandoutDto.Request request) {

        UpdateHandoutData.Command command = request.toCommand(id);
        UpdateHandoutData.Result result = updateHandoutUseCase.updateHandout(command);
        UpdateHandoutDto.Response response = updateHandoutDtoMapper.toResponse(result);

        return ApiResponse.success(response, "수업자료를 성공적으로 수정했습니다.", HttpStatus.OK);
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

        return ApiResponse.success(response, "수업자료 목록을 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetHandoutDetailDto.Response>> getHandoutDetail(
            @PathVariable Long id) {

        GetHandoutDetailData.Command command = GetHandoutDetailData.Command.from(id);
        GetHandoutDetailData.Result result = getHandoutDetailUseCase.getHandoutDetail(command);
        GetHandoutDetailDto.Response response = getHandoutDetailDtoMapper.toResponse(result);

        return ApiResponse.success(response, "수업자료 상세 조회를 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteHandoutDto.Response>> deleteHandout(
            @PathVariable Long id) {

        DeleteHandoutData.Command command = DeleteHandoutData.Command.from(id);
        DeleteHandoutData.Result result = deleteHandoutUseCase.deleteHandout(command);
        DeleteHandoutDto.Response response = deleteHandoutDtoMapper.toResponse(result);

        return ApiResponse.success(response, "수업자료 삭제를 성공했습니다.", HttpStatus.OK);
    }
}
