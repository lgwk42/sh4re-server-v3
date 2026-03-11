package com.process.sh4re.domain.auth.presentation.controller;

import com.process.sh4re.domain.auth.application.data.SendEmailCommand;
import com.process.sh4re.domain.auth.application.data.SignInCommand;
import com.process.sh4re.domain.auth.application.data.SignInResult;
import com.process.sh4re.domain.auth.application.data.SignUpCommand;
import com.process.sh4re.domain.auth.application.data.SignUpResult;
import com.process.sh4re.domain.auth.application.data.VerifyCodeForFindIdCommand;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForFindIdCommand;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForResetPasswordCommand;
import com.process.sh4re.domain.auth.application.usecase.FindIdUseCase;
import com.process.sh4re.domain.auth.application.usecase.LogOutUseCase;
import com.process.sh4re.domain.auth.application.usecase.RefreshUseCase;
import com.process.sh4re.domain.auth.application.usecase.ResetPasswordUseCase;
import com.process.sh4re.domain.auth.application.usecase.SignInUseCase;
import com.process.sh4re.domain.auth.application.usecase.SignUpUseCase;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.auth.presentation.docs.controller.AuthControllerDocument;
import com.process.sh4re.domain.auth.presentation.dto.SendEmailRequest;
import com.process.sh4re.domain.auth.presentation.dto.SignInRequest;
import com.process.sh4re.domain.auth.presentation.dto.SignInResponse;
import com.process.sh4re.domain.auth.presentation.dto.SignUpRequest;
import com.process.sh4re.domain.auth.presentation.dto.VerifyCodeForFindIdRequest;
import com.process.sh4re.domain.auth.presentation.dto.VerifyTokenForFindIdRequest;
import com.process.sh4re.domain.auth.presentation.dto.VerifyTokenForResetPasswordRequest;
import com.process.sh4re.domain.auth.presentation.mapper.SignInDtoMapper;
import com.process.sh4re.domain.common.dto.ApiResponse;
import com.process.sh4re.global.util.CookieFactory;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController implements AuthControllerDocument {
    private final SignUpUseCase signUpUseCase;
    private final SignInUseCase signInUseCase;
    private final LogOutUseCase logOutUseCase;
    private final ResetPasswordUseCase resetPasswordUseCase;
    private final FindIdUseCase findIdUseCase;
    private final RefreshUseCase refreshUseCase;
    private final CookieFactory cookieFactory;

    @PostMapping("/signup")
    @Override
    public ResponseEntity<ApiResponse<Void>> signUp(
        @Valid @RequestBody SignUpRequest request
    ) {
        SignUpCommand command = request.toCommand();
        SignUpResult result = signUpUseCase.signUp(command);

        return ApiResponse.success("회원가입을 완료했습니다.", HttpStatus.CREATED);
    }

    @PostMapping("/signin")
    public ResponseEntity<ApiResponse<SignInResponse>> signIn(
            @Valid @RequestBody SignInRequest request,
            HttpServletResponse response
    ) {
        SignInCommand command = request.toCommand();
        SignInResult result = signInUseCase.signIn(command);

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
            @Valid @RequestBody SendEmailRequest request
    ) {
        SendEmailCommand command = request.toCommand();

        resetPasswordUseCase.sendEmailForResetPassword(command);

        return ApiResponse.success("비밀번호 변경 URL을 이메일로 발송했습니다.", HttpStatus.OK);
    }

    @PostMapping("/reset-password/token/verify")
    public ResponseEntity<ApiResponse<Void>> verifyTokenForResetPassword(
            @Valid @RequestBody VerifyTokenForResetPasswordRequest request
    ) {
        VerifyTokenForResetPasswordCommand command = request.toCommand();

        resetPasswordUseCase.verifyTokenForResetPassword(command);

        return ApiResponse.success("비밀번호 변경에 성공했습니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/email")
    public ResponseEntity<ApiResponse<Void>> sendEmailForFindId(
            @Valid @RequestBody SendEmailRequest request
    ) {
        SendEmailCommand command = request.toCommand();

        findIdUseCase.sendEmailForFindId(command);

        return ApiResponse.success("아이디 찾기 인증 코드를 이메일로 발송했습니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/code/verify")
    public ResponseEntity<ApiResponse<Void>> verifyCodeForFindId(
            @Valid @RequestBody VerifyCodeForFindIdRequest request
    ) {
        VerifyCodeForFindIdCommand command = request.toCommand();

        findIdUseCase.verifyCodeForFindId(command);

        return ApiResponse.success("아이디 찾기 인증 코드가 일치합니다.", HttpStatus.OK);
    }

    @PostMapping("/find-id/token/verify")
    public ResponseEntity<ApiResponse<Void>> verifyTokenForFindId(
            @Valid @RequestBody VerifyTokenForFindIdRequest request
    ) {
        VerifyTokenForFindIdCommand command = request.toCommand();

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