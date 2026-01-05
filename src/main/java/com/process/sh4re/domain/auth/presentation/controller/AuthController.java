package com.process.sh4re.domain.auth.presentation.controller;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.application.data.*;
import com.process.sh4re.domain.auth.application.usecase.*;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.auth.presentation.dto.*;
import com.process.sh4re.domain.auth.presentation.mapper.SignInDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import com.process.sh4re.global.util.CookieFactory;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final SignUpUseCase signUpUseCase;
    private final SignInUseCase signInUseCase;
    private final LogOutUseCase logOutUseCase;
    private final ResetPasswordUseCase resetPasswordUseCase;
    private final FindIdUseCase findIdUseCase;
    private final RefreshUseCase refreshUseCase;
    private final CookieFactory cookieFactory;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Void>> signUp(
            @Valid @RequestBody SignUpDto.Request request
    ) {
        SignUpData.Command command = request.toCommand();
        SignUpData.Result result = signUpUseCase.signUp(command);

        return ApiResponse.success("회원가입을 완료했습니다.", HttpStatus.CREATED);
    }

    @PostMapping("/signin")
    public ResponseEntity<ApiResponse<SignInDto.Response>> signIn(
            @Valid @RequestBody SignInDto.Request request,
            HttpServletResponse response
    ) {
        SignInData.Command command = request.toCommand();
        SignInData.Result result = signInUseCase.signIn(command);

        Cookie accessCookie = cookieFactory.accessToken(result.accessToken());
        Cookie refreshCookie = cookieFactory.refreshToken(result.refreshToken());

        response.addCookie(accessCookie);
        response.addCookie(refreshCookie);

        return ApiResponse.success(
            SignInDtoMapper.toResponse(result),
            "로그인을 성공했습니다.",
            HttpStatus.OK
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logOut() {
        logOutUseCase.logOut();

        return ApiResponse.success("로그아웃에 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/reset-password/email")
    public ResponseEntity<ApiResponse<Void>> sendEmailForResetPassword(
            @Valid @RequestBody SendEmailDto.Request request
    ) {
        SendEmailData.Command command = request.toCommand();

        resetPasswordUseCase.sendEmailForResetPassword(command);

        return ApiResponse.success("비밀번호 변경 URL을 이메일로 발송했습니다.", HttpStatus.OK);
    }

    @PostMapping("/reset-password/token/verify")
    public ResponseEntity<ApiResponse<Void>> verifyTokenForResetPassword(
            @Valid @RequestBody VerifyTokenForResetPasswordDto.Request request
    ) {
        VerifyTokenForResetPasswordData.Command command = request.toCommand();

        resetPasswordUseCase.verifyTokenForResetPassword(command);

        return ApiResponse.success("비밀번호 변경에 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/email")
    public ResponseEntity<ApiResponse<Void>> sendEmailForFindId(
            @Valid @RequestBody SendEmailDto.Request request
    ) {
        SendEmailData.Command command = request.toCommand();

        findIdUseCase.sendEmailForFindId(command);

        return ApiResponse.success("아이디 찾기 인증 코드를 이메일로 발송했습니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/code/verify")
    public ResponseEntity<ApiResponse<Void>> verifyCodeForFindId(
            @Valid @RequestBody VerifyCodeForFindIdDto.Request request
    ) {
        VerifyCodeForFindIdData.Command command = request.toCommand();

        findIdUseCase.verifyCodeForFindId(command);

        return ApiResponse.success("아이디 찾기 인증 코드가 일치합니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/token/verify")
    public ResponseEntity<ApiResponse<Void>> verifyTokenForFindId(
            @Valid @RequestBody VerifyTokenForFindIdDto.Request request
    ) {
        VerifyTokenForFindIdData.Command command = request.toCommand();

        findIdUseCase.verifyTokenForFindId(command);

        return ApiResponse.success("아아디 찾기 인증 토큰이 일치합니다.", HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<Void>> refresh(
            @AuthenticationPrincipal AuthUser authUser
            ) {
        Actor actor = authUser.toActor();
        refreshUseCase.refresh(actor);

        return ApiResponse.success("토큰 재발급을 성공했습니다.", HttpStatus.OK);
    }
}