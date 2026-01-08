package com.process.sh4re.domain.subject.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.group.application.data.CreateGroupData;
import com.process.sh4re.domain.group.application.data.GetGroupsBySubjectData;
import com.process.sh4re.domain.group.application.usecase.CreateGroupUseCase;
import com.process.sh4re.domain.group.application.usecase.GetGroupsBySubjectUseCase;
import com.process.sh4re.domain.group.presentation.dto.CreateGroupDto;
import com.process.sh4re.domain.group.presentation.dto.GetGroupsBySubjectDto;
import com.process.sh4re.domain.subject.application.data.CreateSubjectData;
import com.process.sh4re.domain.subject.application.data.CreateSubjectUnitData;
import com.process.sh4re.domain.subject.application.data.DeleteSubjectData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectData;
import com.process.sh4re.domain.subject.application.data.UpdateSubjectUnitData;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.CreateSubjectUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.DeleteSubjectUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUnitUseCase;
import com.process.sh4re.domain.subject.application.usecase.UpdateSubjectUseCase;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.CreateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.dto.DeleteSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectDto;
import com.process.sh4re.domain.subject.presentation.dto.UpdateSubjectUnitDto;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.CreateSubjectUnitDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.DeleteSubjectDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectDtoMapper;
import com.process.sh4re.domain.subject.presentation.mapper.UpdateSubjectUnitDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/teacher/subjects")
@RequiredArgsConstructor
public class TeacherSubjectController implements com.process.sh4re.domain.subject.presentation.docs.controller.TeacherSubjectControllerDocument {
    private final CreateSubjectUseCase createSubjectUseCase;
    private final UpdateSubjectUseCase updateSubjectUseCase;
    private final DeleteSubjectUseCase deleteSubjectUseCase;

    private final CreateSubjectUnitUseCase createSubjectUnitUseCase;
    private final UpdateSubjectUnitUseCase updateSubjectUnitUseCase;
    private final DeleteSubjectUnitUseCase deleteSubjectUnitUseCase;
    
    private final CreateGroupUseCase createGroupUseCase;
    private final GetGroupsBySubjectUseCase getGroupsBySubjectUseCase;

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

    @PostMapping("/{subjectId}/groups")
    public ResponseEntity<ApiResponse<CreateGroupDto.Response>> createGroup(
            @PathVariable Long subjectId,
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateGroupDto.Request request
    ) {
        CreateGroupData.Command command = request.toCommand(authUser.toActor(), subjectId);
        CreateGroupData.Result result = createGroupUseCase.createGroup(command);
        return ApiResponse.success(CreateGroupDto.Response.from(result), "그룹 생성을 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{subjectId}/groups")
    public ResponseEntity<ApiResponse<GetGroupsBySubjectDto.Response>> getGroupsBySubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long subjectId
    ) {
        GetGroupsBySubjectData.Command command = new GetGroupsBySubjectData.Command(authUser.toActor(), subjectId);
        GetGroupsBySubjectData.Result result = getGroupsBySubjectUseCase.getGroups(command);
        return ApiResponse.success(GetGroupsBySubjectDto.Response.from(result), "그룹 목록 조회를 성공했습니다.", HttpStatus.OK);
    }
}
