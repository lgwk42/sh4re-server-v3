package com.process.sh4re.domain.assignment.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.assignment.application.data.all.MakeFileAccessUrlData;
import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.application.data.legacy.*;
import com.process.sh4re.domain.assignment.application.data.student.cancel.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.CreateTestCaseData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.DeleteTestCaseData;
import com.process.sh4re.domain.assignment.application.data.teacher.testcase.FixTestCaseData;
import com.process.sh4re.domain.assignment.application.usecase.all.MakeFileAccessUrlUseCase;
import com.process.sh4re.domain.assignment.application.usecase.all.PresignAssignmentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.legacy.*;
import com.process.sh4re.domain.assignment.application.usecase.student.CancelAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.student.FindAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.student.SubmitAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.CreateTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.DeleteTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.application.usecase.teacher.testcase.FixTestCaseForTeacherUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.all.MakeFileAccessUrlDto;
import com.process.sh4re.domain.assignment.presentation.dto.all.PresignAssignmentDto;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.*;
import com.process.sh4re.domain.assignment.presentation.dto.student.cancel.CancelAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindAssignmentDetailedDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.submit.SubmitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.CreateTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.DeleteTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.dto.teacher.testcase.FixTestCaseDto;
import com.process.sh4re.domain.assignment.presentation.mapper.all.MakeFileAccessUrlDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.all.PresignAssignmentDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.*;
import com.process.sh4re.domain.assignment.presentation.mapper.student.cancel.CancelAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.find.FindAssignmentDetailedDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.find.FindUnitAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.submit.SubmitAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.CreateTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.DeleteTestCaseDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.teacher.FixTestCaseDtoMapper;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final PresignAssignmentUseCase presignAssignmentUseCase;
    private final MakeFileAccessUrlUseCase makeFileAccessUrlUseCase;
    private final CreateAssignmentUseCase createAssignmentUseCase;

    private final FixAssignmentUseCase fixAssignmentUseCase;
    private final DeleteAssignmentUseCase deleteAssignmentUseCase;
    private final AssignAssignmentUseCase assignAssignmentUseCase;
    private final FixAssignAssignmentUseCase fixAssignAssignmentUseCase;
    private final DeleteAssignAssignmentUseCase deleteAssignAssignmentUseCase;

    private final CreateTestCaseForTeacherUseCase createTestCaseForTeacherUseCase;
    private final FixTestCaseForTeacherUseCase fixTestCaseForTeacherUseCase;
    private final DeleteTestCaseForTeacherUseCase deleteTestCaseForTeacherUseCase;

    private final FindAssignmentForStudentUseCase findAssignmentForStudentUseCase;
    private final CancelAssignmentForStudentUseCase cancelAssignmentForStudentUseCase;
    private final SubmitAssignmentForStudentUseCase submitAssignmentForStudentUseCase;

    @PostMapping("/files/presign")
    public ResponseEntity<ApiResponse<PresignAssignmentDto.Response>> uploadAssignment(
            @Valid @RequestBody PresignAssignmentDto.Request request
    ) {
        PresignAssignmentData.Command command = request.toCommand();
        PresignAssignmentData.Result result = presignAssignmentUseCase.presignAssignment(command);
        PresignAssignmentDto.Response response = PresignAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일이 성공적으로 업로드됐습니다.", HttpStatus.CREATED);
    }

    @GetMapping("files/{id}/access")
    public ResponseEntity<ApiResponse<MakeFileAccessUrlDto.Response>> makeFileAccessUrl(
            @PathVariable Long id
    ) {
        MakeFileAccessUrlData.Result result = makeFileAccessUrlUseCase.makeFileAccessUrl(id);
        MakeFileAccessUrlDto.Response response = MakeFileAccessUrlDtoMapper.toResponse(result);

        return ApiResponse.success(response, "첨부 파일 조회 URL을 성공적으로 발급했습니다.", HttpStatus.OK);
    }

    @GetMapping("/subject/{id}")
    public ResponseEntity<ApiResponse<FindUnitAssignmentsDto.Response>> findUnitAssignments(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        FindUnitAssignmentsData.Command command = FindUnitAssignmentsData.Command.builder()
                .id(id)
                .actor(actor)
                .build();
        FindUnitAssignmentsData.Result result = findAssignmentForStudentUseCase.execute(command);
        FindUnitAssignmentsDto.Response response = FindUnitAssignmentsDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 조회를 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FindAssignmentDetailedDto.Response>> findAssignmentDetailed(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        FindAssignmentDetailedData.Command command = FindAssignmentDetailedData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        FindAssignmentDetailedData.Result result = findAssignmentForStudentUseCase.execute(command);
        FindAssignmentDetailedDto.Response response = FindAssignmentDetailedDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 조회를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<ApiResponse<SubmitAssignmentsDto.Response>> submitAssignments(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody SubmitAssignmentsDto.Request request
    ) {
        Actor actor = authUser.toActor();
        SubmitAssignmentsData.Command command = request.toCommand(actor, id);
        SubmitAssignmentsData.Result result = submitAssignmentForStudentUseCase.execute(command);
        SubmitAssignmentsDto.Response response = SubmitAssignmentsDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제를 성공적으로 제출했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<CancelAssignmentsDto.Response>> cancelAssignments(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        CancelAssignmentsData.Command command = CancelAssignmentsData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        CancelAssignmentsData.Result result = cancelAssignmentForStudentUseCase.execute(command);
        CancelAssignmentsDto.Response response = CancelAssignmentsDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제를 성공적으로 제출 취소했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/testcases")
    public ResponseEntity<ApiResponse<CreateTestCaseDto.Response>> createTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody CreateTestCaseDto.Request request
    ) {
        Actor actor = authUser.toActor();
        CreateTestCaseData.Command command = request.toCommand(actor, id);
        CreateTestCaseData.Result result = createTestCaseForTeacherUseCase.execute(command);
        CreateTestCaseDto.Response response = CreateTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 생성되었습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/testcase/{id}")
    public ResponseEntity<ApiResponse<FixTestCaseDto.Response>> fixTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody FixTestCaseDto.Request request
    ) {
        Actor actor = authUser.toActor();
        FixTestCaseData.Command command = request.toCommand(actor, id);
        FixTestCaseData.Result result = fixTestCaseForTeacherUseCase.execute(command);
        FixTestCaseDto.Response response = FixTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 수정되었습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{assignmentId}/testcase/{testcaseId}")
    public ResponseEntity<ApiResponse<DeleteTestCaseDto.Response>> deleteTestCase(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        DeleteTestCaseData.Command command = DeleteTestCaseData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        DeleteTestCaseData.Result result = deleteTestCaseForTeacherUseCase.execute(command);
        DeleteTestCaseDto.Response response = DeleteTestCaseDtoMapper.toResponse(result);

        return ApiResponse.success(response, "테스트케이스가 성공적으로 삭제되었습니다.", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateAssignmentDto.Response>> createAssignment(
            @Valid @RequestBody CreateAssignmentDto.Request request
    ) {
        CreateAssignmentData.Command command = request.toCommand();
        CreateAssignmentData.Result result = createAssignmentUseCase.createAssignment(command);
        CreateAssignmentDto.Response response = CreateAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 생성을 성공했습니다.", HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<FixAssignmentDto.Response>> fixAssignment(
            @PathVariable Long id,
            @Valid @RequestBody FixAssignmentDto.Request request
    ) {
        FixAssignmentData.Command command = request.toCommand();
        FixAssignmentData.Result result = fixAssignmentUseCase.fixAssignment(id, command);
        FixAssignmentDto.Response response = FixAssignmentDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제 정보 수정에 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAssignment(
            @PathVariable Long id
    ) {
        deleteAssignmentUseCase.deleteAssignment(id);

        return ApiResponse.success( "과제 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{assignmentId}/assign")
    public ResponseEntity<ApiResponse<Void>> assignAssignment(
            @JsonProperty("assignment_id") @PathVariable Long assignmentId,
            @RequestBody AssignAssignmentDto.Request request
    ) {
        AssignAssignmentData.Command command = request.toCommand();
        assignAssignmentUseCase.assignAssignment(assignmentId, command);

        return ApiResponse.success("과제가 성공적으로 할당되었습니다.", HttpStatus.OK);
    }

    @PatchMapping("/{assignmentId}/assign/{assignId}")
    public ResponseEntity<ApiResponse<Void>> fixAssignAssignment(
            @JsonProperty("assignment_id") @PathVariable Long assignmentId,
            @JsonProperty("assign_id") @PathVariable Long assignId,
            @Valid @RequestBody FixAssignAssignmentDto.Request request
    ) {
        FixAssignAssignmentData.Command command = request.toCommand();
        fixAssignAssignmentUseCase.fixAssignAssignment(assignmentId, assignId, command);

        return ApiResponse.success("과제 할당 정보가 성공적으로 수정되었습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{assignmentId}/assign/{assignId}")
    public ResponseEntity<ApiResponse<Void>> deleteAssignAssignment(
            @JsonProperty("assignment_id") @PathVariable Long assignmentId,
            @JsonProperty("assign_id") @PathVariable Long assignId
    ) {
        deleteAssignAssignmentUseCase.deleteAssignAssignment(assignmentId, assignId);

        return ApiResponse.success("과제 할당이 성공적으로 취소되었습니다.", HttpStatus.OK);
    }
}