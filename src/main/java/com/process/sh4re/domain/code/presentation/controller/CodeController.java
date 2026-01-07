package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.application.data.*;
import com.process.sh4re.domain.code.application.usecase.*;
import com.process.sh4re.domain.code.presentation.docs.controller.CodeControllerDocument;
import com.process.sh4re.domain.code.presentation.dto.*;
import com.process.sh4re.domain.code.presentation.mapper.*;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CodeController implements CodeControllerDocument {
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

    @Override
    @GetMapping("/subjects/{subject_id}/codes")
    public ResponseEntity<ApiResponse<GetCodesListDto.Response>> getCodesList(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable(name = "subject_id") Long subjectId,
            @RequestParam(name = "author_id", required = false) Long authorId,
            @RequestParam(name = "sort", required = false, defaultValue = "RECENT") String sort,
            @RequestParam(name = "last_code_id", required = false) Long lastCodeId) {

        Actor actor = authUser.toActor();
        GetCodesListDto.Request request = new GetCodesListDto.Request(subjectId, authorId, sort, lastCodeId);
        GetCodesListData.Command command = request.toCommand(actor);
        GetCodesListData.Result result = getCodesListUseCase.execute(command);
        GetCodesListDto.Response response = getCodesListDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 목록 조회를 성공했습니다.", HttpStatus.OK);
    }

    @Override
    @GetMapping("/codes/{id}")
    public ResponseEntity<ApiResponse<GetCodeDetailDto.Response>> getCodeDetail(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {

        Actor actor = authUser.toActor();
        GetCodeDetailData.Command command = GetCodeDetailData.Command.builder()
                .actor(actor)
                .codeId(id)
                .build();
        GetCodeDetailData.Result result = getCodeDetailUseCase.execute(command);
        GetCodeDetailDto.Response response = getCodeDetailDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 상세 조회를 성공했습니다.", HttpStatus.OK);
    }

    @Override
    @PostMapping("/codes")
    public ResponseEntity<ApiResponse<CreateCodeDto.Response>> createCode(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateCodeDto.Request request) {

        Actor actor = authUser.toActor();
        CreateCodeData.Command command = request.toCommand(actor);
        CreateCodeData.Result result = createCodeUseCase.execute(command);
        CreateCodeDto.Response response = createCodeMapper.toResponse(result);

        return ApiResponse.success(response, "코드 등록을 성공했습니다.", HttpStatus.CREATED);
    }
    @Override
    @PatchMapping("/codes/{id}")
    public ResponseEntity<ApiResponse<UpdateCodeDto.Response>> updateCode(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody UpdateCodeDto.Request request) {

        Actor actor = authUser.toActor();
        UpdateCodeData.Command command = request.toCommand(actor, id);
        UpdateCodeData.Result result = updateCodeUseCase.execute(command);
        UpdateCodeDto.Response response = updateCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 수정을 성공했습니다.", HttpStatus.OK);
    }

    @Override
    @DeleteMapping("/codes/{id}")
    public ResponseEntity<ApiResponse<DeleteCodeDto.Response>> deleteCode(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {

        Actor actor = authUser.toActor();
        DeleteCodeData.Command command = DeleteCodeData.Command.builder()
                .actor(actor)
                .codeId(id)
                .build();
        DeleteCodeData.Result result = deleteCodeUseCase.execute(command);
        DeleteCodeDto.Response response = deleteCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "코드 삭제를 성공했습니다.", HttpStatus.OK);
    }
    
    @Override
    @PostMapping("/codes/{id}/like")
    public ResponseEntity<ApiResponse<LikeCodeDto.Response>> likeCode(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {

        Actor actor = authUser.toActor();
        LikeCodeData.Command command = LikeCodeData.Command.builder()
                .actor(actor)
                .codeId(id)
                .build();
        LikeCodeData.Result result = likeCodeUseCase.execute(command);
        LikeCodeDto.Response response = likeCodeDtoMapper.toResponse(result);

        return ApiResponse.success(response, "좋아요 상태 변경을 성공했습니다.", HttpStatus.OK);
    }
}
