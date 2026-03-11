package com.process.sh4re.domain.assignment.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.legacy.FindStudentAssignmentData;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FindAssignmentsStudentsUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FindDashboardClassUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FindDashboardClassesUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FindStudentAssignmentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.FindStudentsAssignmentsUseCase;
import com.process.sh4re.domain.assignment.presentation.docs.controller.DashBoardControllerDocument;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.FindStudentAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.FindStudentAssignmentDtoMapper;
import com.process.sh4re.domain.assignment.vo.legacy.AssignmentsVo;
import com.process.sh4re.domain.assignment.vo.legacy.ClassesVo;
import com.process.sh4re.domain.assignment.vo.legacy.StudentsVo;
import com.process.sh4re.domain.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashBoardController implements DashBoardControllerDocument {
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

        return ApiResponse.success(classes, "반별 종홥 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    @GetMapping("/classes/{classNumber}")
    public ResponseEntity<ApiResponse<AssignmentsVo>> findDashboardClass(
            @JsonProperty("class_number") @PathVariable Integer classNumber,
            @JsonProperty("subject_id") @ModelAttribute Long subjectId
    ) {
        AssignmentsVo assignments = findDashboardClassUseCase.findDashboardClassUseCase(classNumber, subjectId);

        return ApiResponse.success(assignments, "특정 반의 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    @GetMapping("/classes/{classNumber}/assignments/{assignmentId}")
    public ResponseEntity<ApiResponse<StudentsVo>> findAssignmentsStudents(
            @JsonProperty("class_number") @PathVariable Integer classNumber,
            @JsonProperty("assignment_id") @PathVariable Long assignmentId
    ) {
        StudentsVo students = findAssignmentsStudentsUseCase.findAssignmentsStudents(classNumber, assignmentId);

        return ApiResponse.success(students, "특정 과제의 학생별 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    @GetMapping("/assignments/{assignmentId}/students/{studentId}")
    public ResponseEntity<ApiResponse<FindStudentAssignmentDto.Response>> findStudentAssignment(
            @JsonProperty("assignment_id") @PathVariable("assignmentId") Long assignmentId,
            @JsonProperty("student_id") @PathVariable("studentId") Long studentId
    ) {
        FindStudentAssignmentData.Result result = findStudentAssignmentUseCase.findStudentAssignment(assignmentId, studentId);
        FindStudentAssignmentDto.Response response = FindStudentAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "특정 학생의 과제 제출물을 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<ApiResponse<AssignmentsVo>> findStudentsAssignments(
            @JsonProperty("student_id") @PathVariable("studentId") Long studentId
    ) {
        AssignmentsVo assignments = findStudentsAssignmentsUseCase.findStudentsAssignments(studentId);

        return ApiResponse.success(assignments, "특정 학생의 과제 수행 현황을 성공적으로 조회했습니다.", HttpStatus.OK);
    }
}
