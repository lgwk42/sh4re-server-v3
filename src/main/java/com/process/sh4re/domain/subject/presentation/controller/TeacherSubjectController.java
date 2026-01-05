package com.process.sh4re.domain.subject.presentation.controller;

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
    private final AddStudentsToSubjectUseCase addStudentsToSubjectUseCase;
    private final AddClassToSubjectUseCase addClassToSubjectUseCase;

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

    @PostMapping("/{id}/students")
    public ResponseEntity<ApiResponse<AddStudentsToSubjectDto.Response>> addStudentsToSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody AddStudentsToSubjectDto.Request request
    ) {
        AddStudentsToSubjectData.Command command = request.toCommand(authUser.toActor());
        AddStudentsToSubjectData.Result result = addStudentsToSubjectUseCase.addStudents(id, command);
        AddStudentsToSubjectDto.Response response = AddStudentsToSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "학생을 성공적으로 추가했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/students/class")
    public ResponseEntity<ApiResponse<AddClassToSubjectDto.Response>> addClassToSubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody AddClassToSubjectDto.Request request
    ) {
        AddClassToSubjectData.Command command = request.toCommand(authUser.toActor());
        AddClassToSubjectData.Result result = addClassToSubjectUseCase.addClass(id, command);
        AddClassToSubjectDto.Response response = AddClassToSubjectDtoMapper.toResponse(result);

        return ApiResponse.success(response, "반 전체 학생을 성공적으로 추가했습니다.", HttpStatus.OK);
    }
}
