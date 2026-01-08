package com.process.sh4re.domain.group.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.group.application.data.AddClassToGroupData;
import com.process.sh4re.domain.group.application.data.AddStudentsToGroupData;
import com.process.sh4re.domain.group.application.data.DeleteGroupData;
import com.process.sh4re.domain.group.application.data.RemoveStudentsFromGroupData;
import com.process.sh4re.domain.group.application.usecase.AddClassToGroupUseCase;
import com.process.sh4re.domain.group.application.usecase.AddStudentsToGroupUseCase;
import com.process.sh4re.domain.group.application.usecase.DeleteGroupUseCase;
import com.process.sh4re.domain.group.application.usecase.RemoveStudentsFromGroupUseCase;
import com.process.sh4re.domain.group.presentation.dto.AddClassToGroupDto;
import com.process.sh4re.domain.group.presentation.dto.AddStudentsToGroupDto;
import com.process.sh4re.domain.group.presentation.dto.DeleteGroupDto;
import com.process.sh4re.domain.group.presentation.dto.RemoveStudentsFromGroupDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/teacher/groups")
@RequiredArgsConstructor
public class TeacherGroupController implements com.process.sh4re.domain.group.presentation.docs.controller.TeacherGroupControllerDocument {

    private final AddStudentsToGroupUseCase addStudentsToGroupUseCase;
    private final AddClassToGroupUseCase addClassToGroupUseCase;
    private final DeleteGroupUseCase deleteGroupUseCase;
    private final RemoveStudentsFromGroupUseCase removeStudentsFromGroupUseCase;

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

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DeleteGroupDto.Response>> deleteGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id
    ) {
        DeleteGroupData.Command command = new DeleteGroupData.Command(authUser.toActor(), id);
        DeleteGroupData.Result result = deleteGroupUseCase.deleteGroup(command);
        return ApiResponse.success(DeleteGroupDto.Response.from(result), "그룹 삭제를 성공했습니다.", HttpStatus.OK);
    }

    @DeleteMapping("/{id}/students")
    public ResponseEntity<ApiResponse<RemoveStudentsFromGroupDto.Response>> removeStudentsFromGroup(
            @AuthenticationPrincipal AuthUser authUser,
            @PathVariable Long id,
            @Valid @RequestBody RemoveStudentsFromGroupDto.Request request
    ) {
        RemoveStudentsFromGroupData.Command command = request.toCommand(authUser.toActor());
        RemoveStudentsFromGroupData.Result result = removeStudentsFromGroupUseCase.removeStudents(id, command);
        return ApiResponse.success(RemoveStudentsFromGroupDto.Response.from(result), "그룹에서 학생 제거를 성공했습니다.", HttpStatus.OK);
    }
}
