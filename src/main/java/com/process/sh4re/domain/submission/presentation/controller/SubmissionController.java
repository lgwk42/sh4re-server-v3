package com.process.sh4re.domain.submission.presentation.controller;

import com.process.sh4re.domain.submission.application.data.CancelSubmissionData;
import com.process.sh4re.domain.submission.application.data.FindSubmissionData;
import com.process.sh4re.domain.submission.application.data.SubmitSubmissionData;
import com.process.sh4re.domain.submission.application.usecase.CancelSubmissionUseCase;
import com.process.sh4re.domain.submission.application.usecase.FindSubmissionUseCase;
import com.process.sh4re.domain.submission.application.usecase.SubmitSubmissionUseCase;
import com.process.sh4re.domain.submission.presentation.docs.controller.SubmissionControllerDocument;
import com.process.sh4re.domain.submission.presentation.dto.CancelSubmissionDto;
import com.process.sh4re.domain.submission.presentation.dto.FindSubmissionDto;
import com.process.sh4re.domain.submission.presentation.dto.SubmitSubmissionDto;
import com.process.sh4re.domain.submission.presentation.mapper.CancelSubmissionDtoMapper;
import com.process.sh4re.domain.submission.presentation.mapper.FindSubmissionDtoMapper;
import com.process.sh4re.domain.submission.presentation.mapper.SubmitSubmissionDtoMapper;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/submissions")
public class SubmissionController implements SubmissionControllerDocument {
    private final SubmitSubmissionUseCase submitSubmissionUseCase;
    private final FindSubmissionUseCase findSubmissionUseCase;
    private final CancelSubmissionUseCase cancelSubmissionUseCase;

    // 과제 제출
    @PostMapping("/group-assignments/{id}/submit")
    public ResponseEntity<ApiResponse<SubmitSubmissionDto.Response>> submitSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody SubmitSubmissionDto.Request request
    ) {
        Actor actor = authUser.toActor();
        SubmitSubmissionData.Command command = request.toCommand(actor, id);
        SubmitSubmissionData.Result result = submitSubmissionUseCase.execute(command);
        SubmitSubmissionDto.Response response = SubmitSubmissionDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제를 성공적으로 제출했습니다.", HttpStatus.OK);
    }

    // 과제 제출 조회
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FindSubmissionDto.Response>> findSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        FindSubmissionData.Command command = FindSubmissionData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        FindSubmissionData.Result result = findSubmissionUseCase.execute(command);
        FindSubmissionDto.Response response = FindSubmissionDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제를 성공적으로 조회했습니다.", HttpStatus.OK);
    }

    // 과제 제출 취소
    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<CancelSubmissionDto.Response>> cancelSubmission(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        Actor actor = authUser.toActor();
        CancelSubmissionData.Command command = CancelSubmissionData.Command.builder()
                .actor(actor)
                .id(id)
                .build();
        CancelSubmissionData.Result result = cancelSubmissionUseCase.execute(command);
        CancelSubmissionDto.Response response = CancelSubmissionDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과제를 성공적으로 제출 취소했습니다.", HttpStatus.OK);
    }
}
