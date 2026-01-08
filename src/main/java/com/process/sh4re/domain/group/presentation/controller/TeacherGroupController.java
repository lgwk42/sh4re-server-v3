package com.process.sh4re.domain.group.presentation.controller;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.group.application.data.*;
import com.process.sh4re.domain.group.application.usecase.*;
import com.process.sh4re.domain.group.presentation.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teacher/groups")
@RequiredArgsConstructor
public class TeacherGroupController {

    private final CreateGroupUseCase createGroupUseCase;
    private final AddStudentsToGroupUseCase addStudentsToGroupUseCase;
    private final AddClassToGroupUseCase addClassToGroupUseCase;
    private final GetGroupsBySubjectUseCase getGroupsBySubjectUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateGroupDto.Response>> createGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @Valid @RequestBody CreateGroupDto.Request request
    ) {
        CreateGroupData.Command command = request.toCommand(authUser.toActor());
        CreateGroupData.Result result = createGroupUseCase.createGroup(command);
        return ApiResponse.success(CreateGroupDto.Response.from(result), "그룹 생성을 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<ApiResponse<GetGroupsBySubjectDto.Response>> getGroupsBySubject(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long subjectId
    ) {
        GetGroupsBySubjectData.Command command = new GetGroupsBySubjectData.Command(authUser.toActor(), subjectId);
        GetGroupsBySubjectData.Result result = getGroupsBySubjectUseCase.getGroups(command);
        return ApiResponse.success(GetGroupsBySubjectDto.Response.from(result), "그룹 목록 조회를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/students")
    public ResponseEntity<ApiResponse<AddStudentsToGroupDto.Response>> addStudentsToGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody AddStudentsToGroupDto.Request request
    ) {
        AddStudentsToGroupData.Command command = request.toCommand(authUser.toActor());
        AddStudentsToGroupData.Result result = addStudentsToGroupUseCase.addStudents(id, command);
        return ApiResponse.success(AddStudentsToGroupDto.Response.from(result), "그룹에 학생 추가를 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/{id}/students/class")
    public ResponseEntity<ApiResponse<AddClassToGroupDto.Response>> addClassToGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody AddClassToGroupDto.Request request
    ) {
        AddClassToGroupData.Command command = request.toCommand(authUser.toActor());
        AddClassToGroupData.Result result = addClassToGroupUseCase.addClass(id, command);
        return ApiResponse.success(AddClassToGroupDto.Response.from(result), "그룹에 반 전체 학생 추가를 성공했습니다.", HttpStatus.OK);
    }
}
