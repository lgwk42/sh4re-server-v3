package com.process.sh4re.domain.code.presentation.controller;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.usecase.CreateCommentUseCase;
import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import com.process.sh4re.domain.code.presentation.mapper.CreateCommentDtoMapper;
import com.process.sh4re.global.dto.ApiResponse;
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
}
