package com.process.sh4re.domain.user.presentation.docs.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.user.presentation.docs.request.EditStudentRequestDoc;
import com.process.sh4re.domain.user.presentation.docs.request.RegisterStudentRequestDoc;
import com.process.sh4re.domain.user.presentation.docs.response.EditStudentResponseDoc;
import com.process.sh4re.domain.user.presentation.docs.response.GetAllStudentsResponseDoc;
import com.process.sh4re.domain.user.presentation.docs.response.RegisterStudentResponseDoc;
import com.process.sh4re.domain.user.presentation.dto.EditStudentDto;
import com.process.sh4re.domain.user.presentation.dto.RegisterStudentDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

@Tag(name = "User Management API", description = "학생 관리 API")
public interface UserManagementControllerDocument {

    @Operation(summary = "학생 목록 조회", description = "관리자가 학생 목록을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 목록 조회 성공",
                    content = @Content(schema = @Schema(implementation = GetAllStudentsResponseDoc.class)))
    })
    ResponseEntity<?> getAllStudents(
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "학생 등록", description = "학생 정보를 등록합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "학생 등록 성공",
                    content = @Content(schema = @Schema(implementation = RegisterStudentResponseDoc.class)))
    })
    ResponseEntity<?> registerStudent(
            @RequestBody(
                    description = "학생 등록 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = RegisterStudentRequestDoc.class))
            )
            RegisterStudentDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    );

    @Operation(summary = "학생 정보 수정", description = "학생 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 정보 수정 성공",
                    content = @Content(schema = @Schema(implementation = EditStudentResponseDoc.class)))
    })
    ResponseEntity<?> editStudent(
            @RequestBody(
                    description = "학생 정보 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = EditStudentRequestDoc.class))
            )
            EditStudentDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    );
}
