package com.process.sh4re.domain.assignment.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.FindStudentAssignmentData;
import com.process.sh4re.domain.assignment.application.usecase.*;
import com.process.sh4re.domain.assignment.presentation.dto.FindStudentAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.mapper.FindStudentAssignmentDtoMapper;
import com.process.sh4re.domain.assignment.presentation.vo.AssignmentsVo;
import com.process.sh4re.domain.assignment.presentation.vo.ClassesVo;
import com.process.sh4re.domain.assignment.presentation.vo.StudentsVo;
import com.process.sh4re.global.exception.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardController {
    private final FindDashboardClassesUseCase findDashboardClassesUseCase;
    private final FindDashboardClassUseCase findDashboardClassUseCase;
    private final FindAssignmentsStudentsUseCase findAssignmentsStudentsUseCase;
    private final FindStudentAssignmentUseCase findStudentAssignmentUseCase;
    private final FindStudentsAssignmentsUseCase findStudentsAssignmentsUseCase;

    @GetMapping("/classes")
    public ResponseEntity<ApiResponse<ClassesVo>> findDashboardClasses(
            @ModelAttribute Long subjectId
    ) {
        ClassesVo classes = findDashboardClassesUseCase.findDashboardClasses(subjectId);

        return ResponseEntity.ok(ApiResponse.success(classes, "반별 종홥 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK));
    }

    @GetMapping("/classes/{classNumber}")
    public ResponseEntity<ApiResponse<AssignmentsVo>> findDashboardClass(
            @JsonProperty("class_number") @PathVariable Integer classNumber,
            @JsonProperty("subject_id") @ModelAttribute Long subjectId
    ) {
        AssignmentsVo assignments = findDashboardClassUseCase.findDashboardClassUseCase(classNumber, subjectId);

        return ResponseEntity.ok(ApiResponse.success(assignments, "특정 반의 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK));
    }

    @GetMapping("/classes/{classNumber}/assignments/{assignmentId}")
    public ResponseEntity<ApiResponse<StudentsVo>> findAssignmentsStudents(
            @JsonProperty("class_number") @PathVariable Integer classNumber,
            @JsonProperty("assignment_id") @PathVariable Long assignmentId
    ) {
        StudentsVo students = findAssignmentsStudentsUseCase.findAssignmentsStudents(classNumber, assignmentId);

        return ResponseEntity.ok(ApiResponse.success(students, "특정 과제의 학생별 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK));
    }

    @GetMapping("/assignments/{assignmentId}/students/{studentId}")
    public ResponseEntity<ApiResponse<FindStudentAssignmentDto.Response>> findStudentAssignment(
            @JsonProperty("assignment_id") @PathVariable("assignmentId") Long assignmentId,
            @JsonProperty("student_id") @PathVariable("studentId") Long studentId
    ) {
        FindStudentAssignmentData.Result result = findStudentAssignmentUseCase.findStudentAssignment(assignmentId, studentId);
        FindStudentAssignmentDto.Response response = FindStudentAssignmentDtoMapper.toResponse(result);

        return ResponseEntity.ok(ApiResponse.success(response, "특정 학생의 과제 제출물을 성공적으로 조회했습니다.", HttpStatus.OK));
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<ApiResponse<AssignmentsVo>> findStudentsAssignments(
            @JsonProperty("student_id") @PathVariable("studentId") Long studentId
    ) {
        AssignmentsVo assignments = findStudentsAssignmentsUseCase.findStudentsAssignments(studentId);

        return ResponseEntity.ok(ApiResponse.success(assignments, "특정 학생의 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK));
    }
}
