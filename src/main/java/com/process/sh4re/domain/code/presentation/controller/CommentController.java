package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.application.data.UpdateCommentData;
import com.process.sh4re.domain.code.application.usecase.CreateCommentUseCase;
import com.process.sh4re.domain.code.application.usecase.DeleteCommentUseCase;
import com.process.sh4re.domain.code.application.usecase.UpdateCommentUseCase;
import com.process.sh4re.domain.code.presentation.docs.controller.CommentControllerDocument;
import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import com.process.sh4re.domain.code.presentation.dto.DeleteCommentDto;
import com.process.sh4re.domain.code.presentation.dto.UpdateCommentDto;
import com.process.sh4re.domain.code.presentation.mapper.CreateCommentDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.DeleteCommentDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.UpdateCommentDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController implements CommentControllerDocument {
    private final CreateCommentUseCase createCommentUseCase;
    private final CreateCommentDtoMapper createCommentDtoMapper;
    private final UpdateCommentUseCase updateCommentUseCase;
    private final UpdateCommentDtoMapper updateCommentDtoMapper;
    private final DeleteCommentDtoMapper deleteCommentDtoMapper;
    private final DeleteCommentUseCase deleteCommentUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCommentDto.Response>> createComment(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateCommentDto.Request request) {

        Actor actor = authUser.toActor();
        CreateCommentData.Command command = request.toCommand(actor);
        CreateCommentData.Result result = createCommentUseCase.execute(command);
        CreateCommentDto.Response response = createCommentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "댓글 등록을 성공했습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateCommentDto.Response>> updateComment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody UpdateCommentDto.Request request) {

        Actor actor = authUser.toActor();
        UpdateCommentData.Command command = request.toCommand(actor, id);
        UpdateCommentData.Result result = updateCommentUseCase.execute(command);
        UpdateCommentDto.Response response = updateCommentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "댓글 수정을 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteCommentDto.Response>> deleteComment(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {

        Actor actor = authUser.toActor();
        DeleteCommentData.Command command = DeleteCommentData.Command.builder()
                .actor(actor)
                .commentId(id)
                .build();
        DeleteCommentData.Result result = deleteCommentUseCase.execute(command);
        DeleteCommentDto.Response response = deleteCommentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "댓글 삭제를 성공했습니다.", HttpStatus.OK);
    }
}
