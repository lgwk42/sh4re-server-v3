package com.process.sh4re.domain.subject.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.application.data.GetSubjectsListData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.GetSubjectsListUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.dto.GetSubjectsListDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectUnitDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.GetSubjectsListDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectUnitDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {
    private final GetSubjectsListUseCase getSubjectsListUseCase;
    private final CreateSubjectUnitUseCase createSubjectUnitUseCase;
    private final UpdateSubjectUnitUseCase updateSubjectUnitUseCase;
    private final DeleteSubjectUnitUseCase deleteSubjectUnitUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetSubjectsListDto.Response>> getSubjectsList(
            @AuthenticationPrincipal AuthUser authUser,
            @RequestParam(required = false) Integer year) {

        GetSubjectsListDto.Request request = new GetSubjectsListDto.Request(year);
        GetSubjectsListData.Command command = request.toCommand(authUser.toActor());

        GetSubjectsListData.Result result = getSubjectsListUseCase.getSubjectsList(command);
        GetSubjectsListDto.Response response = GetSubjectsListDtoMapper.toResponse(result);

        return ApiResponse.success(response, "과목 목록 조회를 성공했습니다.", HttpStatus.OK);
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

        return ApiResponse.success("단원 정보를 성공적으로 삭제했습니다.", HttpStatus.OK);
    }
}
