package com.process.sh4re.domain.code.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.code.presentation.docs.request.HideCodeByTeacherRequestDoc;
import com.process.sh4re.domain.code.presentation.docs.response.DeleteCodeByTeacherResponseDoc;
import com.process.sh4re.domain.code.presentation.docs.response.HideCodeByTeacherResponseDoc;
import com.process.sh4re.domain.code.presentation.dto.HideCodeByTeacherDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Teacher Code API", description = "선생님 코드 관리 API")
public interface TeacherCodeControllerDocument {

    @Operation(
            summary = "선생님의 코드 삭제",
            description = "선생님이 학생의 코드를 삭제합니다. 선생님 권한이 필요합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 삭제 성공",
                    content = @Content(
                            schema = @Schema(implementation = DeleteCodeByTeacherResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> deleteCodeByTeacher(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "선생님의 코드 숨김 처리",
            description = "선생님이 학생의 코드를 숨기거나 숨김을 해제합니다. 선생님 권한이 필요합니다."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "코드 숨김 처리 성공",
                    content = @Content(
                            schema = @Schema(implementation = HideCodeByTeacherResponseDoc.class)
                    )
            )
    })
    ResponseEntity<?> hideCodeByTeacher(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "코드 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "코드 숨김 요청 정보",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = HideCodeByTeacherRequestDoc.class)
                    )
            )
            HideCodeByTeacherDto.Request request
    );
}
