package com.process.sh4re.domain.assignment.presentation.docs.controller;

import com.process.sh4re.domain.assignment.presentation.docs.request.AssignAssignmentRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.request.CreateAssignmentRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.request.CreateTestCaseRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.request.FixAssignAssignmentRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.request.FixAssignmentRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.request.FixTestCaseRequestDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.AssignAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.CreateAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.CreateTestCaseResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DeleteAssignAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DeleteAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DeleteTestCaseResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.ExpireAssignAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.FixAssignAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.FixAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.FixTestCaseResponseDoc;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.CreateAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.assignment.FixAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment.AssignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.groupassignment.FixAssignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.CreateTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.FixTestCaseDto;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Assignment Teacher API", description = "교사용 과제 관리 API")
public interface AssignmentTeacherControllerDocument {

    @Operation(summary = "테스트케이스 생성", description = "과제에 대한 테스트케이스를 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "테스트케이스 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateTestCaseResponseDoc.class)))
    })
    ResponseEntity<?> createTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과제 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "테스트케이스 생성 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateTestCaseRequestDoc.class))
            )
            CreateTestCaseDto.Request request
    );

    @Operation(summary = "테스트케이스 수정", description = "기존 테스트케이스를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "테스트케이스 수정 성공",
                    content = @Content(schema = @Schema(implementation = FixTestCaseResponseDoc.class)))
    })
    ResponseEntity<?> fixTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "테스트케이스 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "테스트케이스 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = FixTestCaseRequestDoc.class))
            )
            FixTestCaseDto.Request request
    );

    @Operation(summary = "테스트케이스 삭제", description = "테스트케이스를 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "테스트케이스 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteTestCaseResponseDoc.class)))
    })
    ResponseEntity<?> deleteTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "테스트케이스 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(summary = "과제 생성", description = "새로운 과제를 생성합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 생성 성공",
                    content = @Content(schema = @Schema(implementation = CreateAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> createAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestBody(
                    description = "과제 생성 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CreateAssignmentRequestDoc.class))
            )
            CreateAssignmentDto.Request request
    );

    @Operation(summary = "과제 수정", description = "기존 과제 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 수정 성공",
                    content = @Content(schema = @Schema(implementation = FixAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> fixAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과제 ID", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody(
                    description = "과제 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = FixAssignmentRequestDoc.class))
            )
            FixAssignmentDto.Request request
    );

    @Operation(summary = "과제 삭제", description = "과제를 삭제합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 삭제 성공",
                    content = @Content(schema = @Schema(implementation = DeleteAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> deleteAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과제 ID", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(summary = "그룹 과제 할당", description = "과제를 그룹에 할당합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 할당 성공",
                    content = @Content(schema = @Schema(implementation = AssignAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> assignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "과제 ID", required = true, example = "1")
            @PathVariable("assignment_id") Long assignmentId,
            @Parameter(description = "그룹 ID", required = true, example = "2")
            @PathVariable("group_id") Long groupId,
            @RequestBody(
                    description = "과제 할당 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = AssignAssignmentRequestDoc.class))
            )
            AssignAssignmentDto.Request request
    );

    @Operation(summary = "그룹 과제 할당 수정", description = "그룹 과제 할당 정보를 수정합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 할당 수정 성공",
                    content = @Content(schema = @Schema(implementation = FixAssignAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> fixAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 과제 ID", required = true, example = "10")
            @PathVariable Long id,
            @RequestBody(
                    description = "과제 할당 수정 요청",
                    required = true,
                    content = @Content(schema = @Schema(implementation = FixAssignAssignmentRequestDoc.class))
            )
            FixAssignAssignmentDto.Request request
    );

    @Operation(summary = "그룹 과제 할당 취소", description = "그룹 과제 할당을 취소합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 할당 취소 성공",
                    content = @Content(schema = @Schema(implementation = DeleteAssignAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> deleteAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 과제 ID", required = true, example = "10")
            @PathVariable Long id
    );

    @Operation(summary = "그룹 과제 만료", description = "그룹 과제를 만료 처리합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "과제 만료 성공",
                    content = @Content(schema = @Schema(implementation = ExpireAssignAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> expireAssignAssignment(
            @AuthenticationPrincipal AuthUser authUser,
            @Parameter(description = "그룹 과제 ID", required = true, example = "10")
            @PathVariable Long id
    );
}
