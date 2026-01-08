package com.process.sh4re.domain.group.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.group.presentation.dto.AddStudentsToGroupDto;
import com.process.sh4re.domain.group.presentation.dto.AddClassToGroupDto;
import com.process.sh4re.domain.group.presentation.dto.DeleteGroupDto;
import com.process.sh4re.domain.group.presentation.dto.RemoveStudentsFromGroupDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Teacher Group API", description = "Teacher 전용 Group 관련 API")
public interface TeacherGroupControllerDocument {

    @Operation(summary = "그룹에 학생 추가", description = "특정 그룹에 학생들을 추가합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 추가 성공",
                    content = @Content(schema = @Schema(implementation = AddStudentsToGroupDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<AddStudentsToGroupDto.Response>> addStudentsToGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 ID", required = true) @PathVariable Long id,
            AddStudentsToGroupDto.Request request
    );

    @Operation(summary = "그룹에 반 전체 추가", description = "그룹에 특정 반 전체를 추가합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "반 추가 성공",
                    content = @Content(schema = @Schema(implementation = AddClassToGroupDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<AddClassToGroupDto.Response>> addClassToGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 ID", required = true) @PathVariable Long id,
            AddClassToGroupDto.Request request
    );

    @Operation(summary = "그룹 삭제", description = "그룹을 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "그룹 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteGroupDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<DeleteGroupDto.Response>> deleteGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 ID", required = true) @PathVariable Long id
    );

    @Operation(summary = "그룹에서 학생 제거", description = "그룹에서 특정 학생들을 제거합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 제거 성공",
                    content = @Content(schema = @Schema(implementation = RemoveStudentsFromGroupDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<RemoveStudentsFromGroupDto.Response>> removeStudentsFromGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 ID", required = true) @PathVariable Long id,
            RemoveStudentsFromGroupDto.Request request
    );
}
