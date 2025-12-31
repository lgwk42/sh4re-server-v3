package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.data.*;
import com.process.sh4re.domain.code.application.usecase.*;
import com.process.sh4re.domain.code.presentation.dto.*;
import com.process.sh4re.domain.code.presentation.mapper.*;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
@RequestMapping("/api/codes")
@RequiredArgsConstructor
public class CodeController {
    private final CreateCodeUseCase createCodeUseCase;
    private final UpdateCodeUseCase updateCodeUseCase;
    private final LikeCodeUseCase likeCodeUseCase;
    private final DeleteCodeUseCase deleteCodeUseCase;
    private final GetCodeDetailUseCase getCodeDetailUseCase;
    private final GetCodesListUseCase getCodesListUseCase;
    private final CreateCodeDtoMapper createCodeMapper;
    private final UpdateCodeDtoMapper updateCodeDtoMapper;
    private final LikeCodeDtoMapper likeCodeDtoMapper;
    private final DeleteCodeDtoMapper deleteCodeDtoMapper;
    private final GetCodeDetailDtoMapper getCodeDetailDtoMapper;
    private final GetCodesListDtoMapper getCodesListDtoMapper;

    @GetMapping
    public ApiResponse<GetCodesListDto.Response> getCodesList(
            @RequestParam(name = "subject_id") Long subjectId,
            @RequestParam(name = "author_id", required = false) Long authorId,
            @RequestParam(name = "sort", required = false, defaultValue = "POPULAR") String sort) {

        GetCodesListDto.Request request = new GetCodesListDto.Request(subjectId, authorId, sort);
        GetCodesListData.GetCodesListCommand command = request.toCommand();
        GetCodesListData.GetCodesListResult result = getCodesListUseCase.getCodesList(command);
        GetCodesListDto.Response response = getCodesListDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 목록 조회를 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ApiResponse<GetCodeDetailDto.Response> getCodeDetail(@PathVariable Long id) {

        GetCodeDetailData.GetCodeDetailCommand command = GetCodeDetailData.GetCodeDetailCommand.from(id);
        GetCodeDetailData.GetCodeDetailResult result = getCodeDetailUseCase.getCodeDetail(command);
        GetCodeDetailDto.Response response = getCodeDetailDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 상세 조회를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping
    public ApiResponse<CreateCodeDto.Response> createCode(@Valid @RequestBody CreateCodeDto.Request request) {

        CreateCodeData.CreateCodeCommand command = request.toCommand();
        CreateCodeData.CreateCodeResult result = createCodeUseCase.createCode(command);
        CreateCodeDto.Response response = createCodeMapper.toResponse(result);

        return ApiResponse.success(response, "코드 등록을 성공했습니다.", HttpStatus.CREATED);

    }

    @PatchMapping("/{id}")
    public ApiResponse<UpdateCodeDto.Response> updateCode(@PathVariable Long id, @Valid @RequestBody UpdateCodeDto.Request request) {

        UpdateCodeData.UpdateCodeCommand command = request.toCommand(id);
        UpdateCodeData.UpdateCodeResult result = updateCodeUseCase.updateCode(command);
        UpdateCodeDto.Response response = updateCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 수정을 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ApiResponse<DeleteCodeDto.Response> deleteCode(@PathVariable Long id) {

        DeleteCodeData.DeleteCodeCommand command = DeleteCodeData.DeleteCodeCommand.from(id);
        DeleteCodeData.DeleteCodeResult result = deleteCodeUseCase.deleteCode(command);
        DeleteCodeDto.Response response = deleteCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/like")
    public ApiResponse<LikeCodeDto.Response> likeCode(@PathVariable Long id) {

        LikeCodeData.LikeCodeCommand command = LikeCodeData.LikeCodeCommand.from(id);
        LikeCodeData.LikeCodeResult result = likeCodeUseCase.likeCode(command);
        LikeCodeDto.Response response = likeCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "좋아요 상태 변경을 성공했습니다.", HttpStatus.OK);
    }
}
