package com.process.sh4re.domain.user.presentation.controller;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.application.data.GetUserProfileData;
import com.process.sh4re.domain.user.application.data.WithdrawUserData;
import com.process.sh4re.domain.user.application.usecase.ChangeThemeUseCase;
import com.process.sh4re.domain.user.application.usecase.GetMyProfileUseCase;
import com.process.sh4re.domain.user.application.usecase.GetUserProfileUseCase;
import com.process.sh4re.domain.user.application.usecase.WithdrawUserUseCase;
import com.process.sh4re.domain.user.presentation.docs.controller.UserControllerDocument;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;
import com.process.sh4re.domain.user.presentation.dto.GetMyProfileDto;
import com.process.sh4re.domain.user.presentation.dto.GetUserProfileDto;
import com.process.sh4re.domain.user.presentation.mapper.ChangeThemeDtoMapper;
import com.process.sh4re.domain.user.presentation.mapper.GetMyProfileDtoMapper;
import com.process.sh4re.domain.user.presentation.mapper.GetUserProfileDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController implements UserControllerDocument {
    private final ChangeThemeUseCase changeThemeUseCase;
    private final GetMyProfileUseCase getMyProfileUseCase;
    private final GetUserProfileUseCase getUserProfileUseCase;
    private final WithdrawUserUseCase withdrawUserUseCase;

    @PatchMapping("/theme")
    public ResponseEntity<ApiResponse<ChangeThemeDto.Response>> changeTheme(
        @Valid @RequestBody ChangeThemeDto.Request request,
        @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        ChangeThemeData.Command command = request.toCommand(actor);
        ChangeThemeData.Result result = changeThemeUseCase.execute(command);

        return ApiResponse.success(
            ChangeThemeDtoMapper.toResponse(result),
            "테마 변경을 성공했습니다.",
            HttpStatus.OK
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<GetMyProfileDto.Response>> getMyProfile(
        @AuthenticationPrincipal AuthUser authUser
    ) {
        Actor actor = authUser.toActor();
        GetMyProfileData.Command command = new GetMyProfileData.Command(actor);
        GetMyProfileData.Result result = getMyProfileUseCase.execute(command);

        return ApiResponse.success(
            GetMyProfileDtoMapper.toResponse(result),
            "본인 조회를 성공했습니다.",
            HttpStatus.OK
        );
    }

    // TODO: 여기도 구현해야하긴 함 (but not MVP)
    @DeleteMapping("/me")
    public ResponseEntity<ApiResponse<Object>> withdrawUser() {
        WithdrawUserData.Command command = new WithdrawUserData.Command(0L);
        WithdrawUserData.Result result = withdrawUserUseCase.execute(command);

        return ApiResponse.success("회원 탈퇴를 성공했습니다.", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetUserProfileDto.Response>> getUserProfile(
        @PathVariable Long id
    ) {
        GetUserProfileData.Command command = new GetUserProfileData.Command(id);
        GetUserProfileData.Result result = getUserProfileUseCase.execute(command);

        return ApiResponse.success(
            GetUserProfileDtoMapper.toResponse(result),
            "사용자 프로필 조회를 성공했습니다.",
            HttpStatus.OK
        );
    }
}
