package com.process.sh4re.domain.assignment.presentation.controller;

import com.process.sh4re.domain.assignment.application.data.legacy.*;
import com.process.sh4re.domain.assignment.application.data.student.cancel.CancelAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindAssignmentDetailedData;
import com.process.sh4re.domain.assignment.application.data.student.find.FindUnitAssignmentsData;
import com.process.sh4re.domain.assignment.application.data.student.submit.SubmitAssignmentsData;
import com.process.sh4re.domain.assignment.application.usecase.legacy.*;
import com.process.sh4re.domain.assignment.application.usecase.student.CancelAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.student.FindAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.application.usecase.student.SubmitAssignmentForStudentUseCase;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.*;
import com.process.sh4re.domain.assignment.presentation.dto.student.cancel.CancelAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindAssignmentDetailedDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.find.FindUnitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.dto.student.submit.SubmitAssignmentsDto;
import com.process.sh4re.domain.assignment.presentation.mapper.legacy.*;
import com.process.sh4re.domain.assignment.presentation.mapper.student.cancel.CancelAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.find.FindAssignmentDetailedDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.find.FindUnitAssignmentsDtoMapper;
import com.process.sh4re.domain.assignment.presentation.mapper.student.submit.SubmitAssignmentsDtoMapper;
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
public class AssignmentStudentController {
    private final FindAssignmentForStudentUseCase findAssignmentForStudentUseCase;
    private final CancelAssignmentForStudentUseCase cancelAssignmentForStudentUseCase;
    private final SubmitAssignmentForStudentUseCase submitAssignmentForStudentUseCase;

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
}