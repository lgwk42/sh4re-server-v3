package com.process.sh4re.domain.submission.presentation.controller;

import com.process.sh4re.domain.submission.application.data.CancelAssignmentsData;
import com.process.sh4re.domain.submission.application.data.SubmitAssignmentsData;
import com.process.sh4re.domain.submission.application.usecase.CancelAssignmentForStudentUseCase;
import com.process.sh4re.domain.submission.application.usecase.SubmitAssignmentForStudentUseCase;
import com.process.sh4re.domain.submission.presentation.dto.CancelAssignmentsDto;
import com.process.sh4re.domain.submission.presentation.dto.SubmitAssignmentsDto;
import com.process.sh4re.domain.submission.presentation.mapper.CancelAssignmentsDtoMapper;
import com.process.sh4re.domain.submission.presentation.mapper.SubmitAssignmentsDtoMapper;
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
@RequiredArgsConstructor
@RequestMapping("/api/submission")
public class SubmissionController {
    private final CancelAssignmentForStudentUseCase cancelAssignmentForStudentUseCase;
    private final SubmitAssignmentForStudentUseCase submitAssignmentForStudentUseCase;

    // 과제 제출 - Submission에서 관리합니다
    @PostMapping("/group-assignment/{id}/submit")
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
