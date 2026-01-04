package com.process.sh4re.domain.user.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.user.application.data.GetAllStudentsData;
import com.process.sh4re.domain.user.application.usecase.GetAllStudentsUseCase;
import com.process.sh4re.domain.user.presentation.dto.GetAllStudentsDto;
import com.process.sh4re.domain.user.presentation.mapper.GetAllStudentsDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/management")
@RequiredArgsConstructor
public class UserManagementController {

    private final GetAllStudentsUseCase getAllStudentsUseCase;

    @GetMapping("/students")
    public ApiResponse<GetAllStudentsDto.Response> getAllStudents(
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
}
