package com.process.sh4re.domain.subject.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.subject.application.data.*;
import com.process.sh4re.domain.subject.application.usecase.*;
import com.process.sh4re.domain.subject.presentation.dto.*;
import com.process.sh4re.domain.subject.presentation.mapper.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teacher/subjects")
@RequiredArgsConstructor
public class TeacherSubjectController {
    private final CreateSubjectUseCase createSubjectUseCase;
    private final UpdateSubjectUseCase updateSubjectUseCase;
    private final DeleteSubjectUseCase deleteSubjectUseCase;

    private final CreateSubjectUnitUseCase createSubjectUnitUseCase;
    private final UpdateSubjectUnitUseCase updateSubjectUnitUseCase;
    private final DeleteSubjectUnitUseCase deleteSubjectUnitUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateSubjectDto.Response>> createSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateSubjectDto.Request request,
            @AuthenticationPrincipal AuthUser authUser1
    ) {
        Actor actor = authUser.toActor();
        CreateSubjectData.Command command = request.toCommand(actor);
        CreateSubjectData.Result result = createSubjectUseCase.createSubject(command);
        CreateSubjectDto.Response response = CreateSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 생성을 성공했습니다.", HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UpdateSubjectDto.Response>> updateSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody UpdateSubjectDto.Request request) {
        Actor actor = authUser.toActor();
        UpdateSubjectData.Command command = request.toCommand(actor, id);
        UpdateSubjectData.Result result = updateSubjectUseCase.updateSubject(command);
        UpdateSubjectDto.Response response = UpdateSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 수정을 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteSubjectDto.Response>> deleteSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id) {
        Actor actor = authUser.toActor();
        DeleteSubjectData.Command command = DeleteSubjectData.Command.from(actor, id);
        DeleteSubjectData.Result result = deleteSubjectUseCase.deleteSubject(command);
        DeleteSubjectDto.Response response = DeleteSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/unit")
    public ResponseEntity<ApiResponse<CreateSubjectUnitDto.Response>> createSubjectUnit(
            @PathVariable Long id,
            @Valid @RequestBody CreateSubjectUnitDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        CreateSubjectUnitData.Command command = request.toCommand(actor);
        CreateSubjectUnitData.Result result = createSubjectUnitUseCase.createSubjectUnit(id, command);
        CreateSubjectUnitDto.Response response = CreateSubjectUnitDtoMapper.toResponse(result);

        return ApiResponse.success(response, "단원 정보를 성공적으로 생성했습니다.", HttpStatus.CREATED);
    }

    @PatchMapping("/{subjectId}/units/{unitId}")
    public ResponseEntity<ApiResponse<UpdateSubjectUnitDto.Response>> updateSubjectUnit(
            @JsonProperty("subject_id") @PathVariable Long subjectId,
            @JsonProperty("unit_id") @PathVariable Long unitId,
            @Valid @RequestBody UpdateSubjectUnitDto.Request request,
            @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        UpdateSubjectUnitData.Command command = request.toCommand(actor);
        UpdateSubjectUnitData.Result result = updateSubjectUnitUseCase.updateSubjectUnit(subjectId, unitId, command);
        UpdateSubjectUnitDto.Response response = UpdateSubjectUnitDtoMapper.toResponse(result);

        return ApiResponse.success(response, "단원 정보를 성공적으로 수정했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{subjectId}/units/{unitId}")
    public ResponseEntity<ApiResponse<Void>> deleteSubjectUnit(
            @JsonProperty("subject_id") @PathVariable Long subjectId,
            @JsonProperty("unit_id") @PathVariable Long unitId,
            @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        deleteSubjectUnitUseCase.deleteSubjectUnit(actor, subjectId, unitId);

        return ApiResponse.success(null, "단원 정보를 성공적으로 삭제했습니다.", HttpStatus.OK);
    }
}
