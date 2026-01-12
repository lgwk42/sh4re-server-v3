package com.process.sh4re.domain.assignment.presentation.docs.controller;

import com.process.sh4re.domain.assignment.presentation.docs.response.FindAssignmentDetailedResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.FindUnitAssignmentsResponseDoc;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Assignment API", description = "학생 과제 조회 API")
public interface AssignmentStudentControllerDocument {

    @Operation(summary = "단원별 과제 조회", description = "학생이 속한 그룹의 단원별 과제를 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 조회 성공",
                    content = @Content(schema = @Schema(implementation = FindUnitAssignmentsResponseDoc.class)))
    })
    ResponseEntity<?> findUnitAssignments(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(summary = "과제 상세 조회", description = "특정 과제의 상세 정보를 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 조회 성공",
                    content = @Content(schema = @Schema(implementation = FindAssignmentDetailedResponseDoc.class)))
    })
    ResponseEntity<?> findAssignmentDetailed(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 과제 ID", required = true, example = "10")
            @PathVariable Long id
    );
}
