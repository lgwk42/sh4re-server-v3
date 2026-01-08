package com.process.sh4re.domain.subject.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Subject API", description = "Subject 관련 API")
public interface SubjectControllerDocument {

    @Operation(summary = "과목 목록 조회", description = "전체 또는 연도별 과목 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과목 목록 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetSubjectsListDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<GetSubjectsListDto.Response>> getSubjectsList(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "연도(필터)") @RequestParam(required = false) Integer year
    );
}
