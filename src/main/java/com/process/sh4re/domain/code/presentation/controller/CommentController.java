package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.application.mapper.DeleteCommentDataMapper;
import com.process.sh4re.domain.code.application.usecase.CreateCommentUseCase;
import com.process.sh4re.domain.code.application.usecase.DeleteCommentUseCase;
import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import com.process.sh4re.domain.code.presentation.dto.DeleteCommentDto;
import com.process.sh4re.domain.code.presentation.mapper.CreateCommentDtoMapper;
import com.process.sh4re.domain.code.presentation.mapper.DeleteCommentDtoMapper;
import com.process.sh4re.global.exception.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CreateCommentUseCase createCommentUseCase;
    private final CreateCommentDtoMapper createCommentDtoMapper;
    private final DeleteCommentDtoMapper deleteCommentDtoMapper;
    private final DeleteCommentDataMapper deleteCommentDataMapper;
    private final DeleteCommentUseCase deleteCommentUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateCommentDto.Response>> createComment(
            @Valid @RequestBody CreateCommentDto.Request request) {

        CreateCommentData.CreateCommentCommand command = request.toCommand();
        CreateCommentData.CreateCommentResult result = createCommentUseCase.createComment(command);
        CreateCommentDto.Response response = createCommentDtoMapper.toResponse(result);

        return ResponseEntity
                .created(URI.create("/api/comments/" + result.id()))
                .body(ApiResponse.success(response, "댓글 등록을 성공했습니다.", HttpStatus.CREATED));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteCommentDto.Response>> deleteComment(@PathVariable Long id) {
        DeleteCommentData.DeleteCommentCommand command = DeleteCommentData.DeleteCommentCommand.from(id);
        DeleteCommentData.DeleteCommentResult result = deleteCommentUseCase.deleteComment(command);
        DeleteCommentDto.Response response = deleteCommentDtoMapper.toResponse(result);

        return ResponseEntity
                .ok()
                .body(ApiResponse.success(response, "댓글 삭제를 성공했습니다.", HttpStatus.OK));
    }
}
