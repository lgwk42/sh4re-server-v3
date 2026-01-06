package com.process.sh4re.domain.auth.presentation.docs.controller;

import com.process.sh4re.domain.auth.presentation.docs.response.SignUpResponseDoc;
import com.process.sh4re.domain.auth.presentation.dto.SignUpDto;
import com.process.sh4re.domain.common.docs.response.ErrorResponseDoc;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Auth API", description = "Auth 관련 API")
public interface AuthControllerDocument {

    @Operation(
        summary = "회원가입",
        description = "새로운 유저의 정보를 입력하여 회원가입을 수행합니다."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "회원가입 성공",
            content = @Content(
                schema = @Schema(implementation = SignUpResponseDoc.class)
            )
        ),
        @ApiResponse(
            responseCode = "409",
            description = "이미 존재하는 사용자입니다.",
            content = @Content(
                schema = @Schema(implementation = ErrorResponseDoc.class)
            )
        )
    })
    ResponseEntity<?> signUp(
        @RequestBody(
            description = "회원가입 요청 정보",
            required = true,
            content = @Content(
                schema = @Schema(implementation = SignUpDto.Request.class)
            )
        )
        SignUpDto.Request request
    );
}
