package com.process.sh4re.domain.code.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.presentation.docs.request.CreateCommentRequestDoc;
import com.process.sh4re.domain.code.presentation.docs.request.UpdateCommentRequestDoc;
import com.process.sh4re.domain.code.presentation.docs.response.CreateCommentResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.DeleteCommentResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.UpdateCommentResponseDoc;
import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import com.process.sh4re.domain.code.presentation.dto.UpdateCommentDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Comment API", description = "댓글 관련 API")
public interface CommentControllerDocument {

    @Operation(
            summary = "댓글 등록",
            description = "코드에 댓글을 작성합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "댓글 등록 성공",
                    content = @Content(
                            schema = @Schema(implementation = CreateCommentResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> createComment(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestBody(
                    description = "댓글 등록 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CreateCommentRequestDoc.class)
                    )
            )
            CreateCommentDto.Request request
    );

    @Operation(
            summary = "댓글 수정",
            description = "작성한 댓글을 수정합니다. 본인이 작성한 댓글만 수정할 수 있습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "댓글 수정 성공",
                    content = @Content(
                            schema = @Schema(implementation = UpdateCommentResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> updateComment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "댓글 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "댓글 수정 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = UpdateCommentRequestDoc.class)
                    )
            )
            UpdateCommentDto.Request request
    );

    @Operation(
            summary = "댓글 삭제",
            description = "작성한 댓글을 삭제합니다. 본인이 작성한 댓글만 삭제할 수 있습니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "댓글 삭제 성공",
                    content = @Content(
                            schema = @Schema(implementation = DeleteCommentResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> deleteComment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "댓글 ID", required = true, example = "1")
            @PathVariable Long id
    );
}
