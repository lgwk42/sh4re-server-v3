package com.process.sh4re.domain.user.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.user.application.data.EditStudentData;
import com.process.sh4re.domain.user.application.data.GetAllStudentsData;
import com.process.sh4re.domain.user.application.data.RegisterStudentData;
import com.process.sh4re.domain.user.application.usecase.EditStudentUseCase;
import com.process.sh4re.domain.user.application.usecase.GetAllStudentsUseCase;
import com.process.sh4re.domain.user.application.usecase.RegisterStudentUseCase;
import com.process.sh4re.domain.user.presentation.docs.controller.UserManagementControllerDocument;
import com.process.sh4re.domain.user.presentation.dto.EditStudentDto;
import com.process.sh4re.domain.user.presentation.dto.GetAllStudentsDto;
import com.process.sh4re.domain.user.presentation.dto.RegisterStudentDto;
import com.process.sh4re.domain.user.presentation.mapper.GetAllStudentsDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/management")
@RequiredArgsConstructor
public class UserManagementController implements UserManagementControllerDocument {

    private final GetAllStudentsUseCase getAllStudentsUseCase;
    private final RegisterStudentUseCase registerStudentUseCase;
    private final EditStudentUseCase editStudentUseCase;

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<GetAllStudentsDto.Response>> getAllStudents(
        @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        GetAllStudentsData.Command command = new GetAllStudentsData.Command(actor);
        GetAllStudentsData.Result result = getAllStudentsUseCase.execute(command);

        return ApiResponse.success(
            GetAllStudentsDtoMapper.toResponse(result),
            "학생 목록을 성공적으로 조회했습니다.",
            HttpStatus.OK
        );
    }

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<Object>> registerStudent(
        @Valid @RequestBody RegisterStudentDto.Request request,
        @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        RegisterStudentData.Command command = request.toCommand(actor);
        registerStudentUseCase.execute(command);

        return ApiResponse.success(
            "학생 정보가 성공적으로 등록되었습니다.",
            HttpStatus.CREATED
        );
    }

    @PatchMapping("/students")
    public ResponseEntity<ApiResponse<Object>> editStudent(
        @RequestBody EditStudentDto.Request request,
        @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        EditStudentData.Command command = request.toCommand(actor);
        editStudentUseCase.execute(command);

        return ApiResponse.success(
            "학생 정보가 성공적으로 수정되었습니다.",
            HttpStatus.OK
        );
    }
}
