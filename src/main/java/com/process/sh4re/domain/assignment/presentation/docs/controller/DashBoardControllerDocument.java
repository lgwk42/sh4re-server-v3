package com.process.sh4re.domain.assignment.presentation.docs.controller;

import com.process.sh4re.domain.assignment.presentation.docs.response.DashboardAssignmentStudentsResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DashboardClassAssignmentsResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DashboardClassesResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DashboardStudentAssignmentResponseDoc;
import com.process.sh4re.domain.assignment.presentation.docs.response.DashboardStudentAssignmentsResponseDoc;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Tag(name = "Dashboard API", description = "대시보드 조회 API")
public interface DashBoardControllerDocument {

    @Operation(summary = "반별 과제 수행 현황 조회", description = "과목 기준으로 반별 수행 현황을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "반별 수행 현황 조회 성공",
                    content = @Content(schema = @Schema(implementation = DashboardClassesResponseDoc.class)))
    })
    ResponseEntity<?> findDashboardClasses(
            @Parameter(description = "과목 ID", required = true, example = "1")
            @RequestParam Long subjectId
    );

    @Operation(summary = "특정 반 과제 수행 현황 조회", description = "특정 반의 과제 수행 현황을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "반 수행 현황 조회 성공",
                    content = @Content(schema = @Schema(implementation = DashboardClassAssignmentsResponseDoc.class)))
    })
    ResponseEntity<?> findDashboardClass(
            @Parameter(description = "반 번호", required = true, example = "1")
            @PathVariable Integer classNumber,
            @Parameter(description = "과목 ID", required = true, example = "1")
            @RequestParam Long subjectId
    );

    @Operation(summary = "특정 과제 학생별 수행 현황 조회", description = "특정 과제에 대한 학생별 수행 현황을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생별 수행 현황 조회 성공",
                    content = @Content(schema = @Schema(implementation = DashboardAssignmentStudentsResponseDoc.class)))
    })
    ResponseEntity<?> findAssignmentsStudents(
            @Parameter(description = "반 번호", required = true, example = "1")
            @PathVariable Integer classNumber,
            @Parameter(description = "과제 ID", required = true, example = "10")
            @PathVariable Long assignmentId
    );

    @Operation(summary = "특정 학생 과제 제출물 조회", description = "특정 학생의 과제 제출물을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 제출물 조회 성공",
                    content = @Content(schema = @Schema(implementation = DashboardStudentAssignmentResponseDoc.class)))
    })
    ResponseEntity<?> findStudentAssignment(
            @Parameter(description = "과제 ID", required = true, example = "10")
            @PathVariable("assignmentId") Long assignmentId,
            @Parameter(description = "학생 ID", required = true, example = "100")
            @PathVariable("studentId") Long studentId
    );

    @Operation(summary = "특정 학생 과제 수행 현황 조회", description = "특정 학생의 과제 수행 현황을 조회합니다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "학생 수행 현황 조회 성공",
                    content = @Content(schema = @Schema(implementation = DashboardStudentAssignmentsResponseDoc.class)))
    })
    ResponseEntity<?> findStudentsAssignments(
            @Parameter(description = "학생 ID", required = true, example = "100")
            @PathVariable("studentId") Long studentId
    );
}
