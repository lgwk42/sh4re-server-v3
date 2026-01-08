package com.process.sh4re.domain.subject.presentation.docs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.DeleteSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;
import com.process.sh4re.domain.group.presentation.dto.CreateGroupDto;
import com.process.sh4re.domain.group.presentation.dto.GetGroupsBySubjectDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Teacher Subject API", description = "Teacher 전용 Subject 관련 API")
public interface TeacherSubjectControllerDocument {

    @Operation(summary = "과목 생성", description = "새 과목을 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과목 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateSubjectDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<CreateSubjectDto.Response>> createSubject(
            @AuthenticationPrincipal AuthUser authUser,
            CreateSubjectDto.Request request,
            @AuthenticationPrincipal AuthUser authUser1
    );

    @Operation(summary = "과목 수정", description = "과목 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과목 수정 성공",
                    content = @Content(schema = @Schema(implementation = UpdateSubjectDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<UpdateSubjectDto.Response>> updateSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과목 ID", required = true) @PathVariable Long id,
            UpdateSubjectDto.Request request
    );

    @Operation(summary = "과목 삭제", description = "과목을 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과목 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteSubjectDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<DeleteSubjectDto.Response>> deleteSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과목 ID", required = true) @PathVariable Long id
    );

    @Operation(summary = "단원 생성", description = "과목의 단원을 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "단원 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateSubjectUnitDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<CreateSubjectUnitDto.Response>> createSubjectUnit(
            @Parameter(description = "과목 ID", required = true) @PathVariable Long id,
            CreateSubjectUnitDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "단원 수정", description = "단원 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "단원 수정 성공",
                    content = @Content(schema = @Schema(implementation = UpdateSubjectUnitDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<UpdateSubjectUnitDto.Response>> updateSubjectUnit(
            @Parameter(description = "과목 ID", required = true) @PathVariable Long subjectId,
            @Parameter(description = "단원 ID", required = true) @PathVariable Long unitId,
            UpdateSubjectUnitDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "단원 삭제", description = "단원을 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "단원 삭제 성공",
                    content = @Content(schema = @Schema(implementation = Void.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<Void>> deleteSubjectUnit(
            @Parameter(description = "과목 ID", required = true) @PathVariable Long subjectId,
            @Parameter(description = "단원 ID", required = true) @PathVariable Long unitId,
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "그룹 생성", description = "과목 내에서 그룹을 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "그룹 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateGroupDto.Response.class)))
    })
    ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<CreateGroupDto.Response>> createGroup(
            @Parameter(description = "과목 ID", required = true) @PathVariable Long subjectId,
            @AuthenticationPrincipal AuthUser authUser,
            CreateGroupDto.Request request
    );

    @Operation(summary = "과목별 그룹 목록 조회", description = "특정 과목의 그룹 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "그룹 목록 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetGroupsBySubjectDto.Response.class)))
    })
        ResponseEntity<com.process.sh4re.domain.common.dto.ApiResponse<GetGroupsBySubjectDto.Response>> getGroupsBySubject(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과목 ID", required = true) @PathVariable Long subjectId
    );
}
