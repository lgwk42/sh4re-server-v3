package com.process.sh4re.domain.group.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.group.presentation.dto.GetMyGroupsDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Group API", description = "Group 관련 API")
public interface GroupControllerDocument {

    @Operation(summary = "내 그룹 목록 조회", description = "사용자가 속한 그룹 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "그룹 목록 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetMyGroupsDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<GetMyGroupsDto.Response>> getMyGroups(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "학년(필터)") @RequestParam(required = false) Integer year,
            @Parameter(description = "학년(필터)") @RequestParam(required = false) Integer grade
    );
}
