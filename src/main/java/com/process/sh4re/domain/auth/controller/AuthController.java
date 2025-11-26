package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.process.sh4re.global.dto.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.process.sh4re.domain.auth.usecase.AuthUseCase;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    // 관련 함수 호출
    private final AuthUseCase authUseCase;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<RegisterResponse>> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
//        authUseCase.registerUser(registerRequest);
//        return ResponseEntity.ok(ApiResponse.success(
//                "회원가입을 완료했습니다.",
//                HttpStatus.CREATED
//        ));
        return null;
    }

    // 로그인
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<ReturnTokens>> login(@Valid @RequestBody LoginRequest loginRequest, HttpServletResponse response) {
//        Map<String, String> response = authUseCase.login(loginRequest, response);
//        return ResponseEntity.ok(ApiResponse.success(
//                ReturnTokens.from(response),
//                "로그인을 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 일단 리퀘스트 지우는데 토큰을 어떻게 받을지 모르겠다
    // 로그아웃
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
//        authUseCase.logout();
//        return ResponseEntity.ok(ApiResponse.success(
//                "로그아웃을 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 비밀번호 변경 - 이메일 전송
    @PostMapping("/reset-password/email")
    public ResponseEntity<ApiResponse<Void>> resetPasswordSendEmail(@Valid @RequestBody SendEmailRequest request) {
//        authUseCase.sendEmailForChangePassword(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                "비밀번호 변경 URL을 이메일로 발송했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 비밀번호 변경 - 이메일 인증
    @PostMapping("/reset-password/token/verify")
    public ResponseEntity<ApiResponse<Void>> resetPasswordCodeVerify(@Valid @RequestBody ResetPasswordCodeVerifyRequest request) {
//        authUseCase.verifyForChangePassword(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                "비밀번호 변경에 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 아이디 조회 - 이메일 전송
    @PostMapping("/find-id/email")
    public ResponseEntity<ApiResponse<Void>> findIdSendEmail(@Valid @RequestBody SendEmailRequest request) {
//        authUseCase.sendEmailForFindId(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                "아이디 찾기 인증 코드를 이메일로 발송했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 아이디 조회 - 이메일 인증
    @PostMapping("/find-id/code/verify")
    public ResponseEntity<ApiResponse<Void>> findIdCodeVerify(@Valid @RequestBody FindIdCodeVerifyRequest request) {
//        authUseCase.codeVerifyForFindId(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                "아이디 찾기 인증 코드가 일치합니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 아이디 조회 - 토큰 인증
    @PostMapping("/find-id/token/verify")
    public ResponseEntity<ApiResponse<Void>> findIdTokenVerify(@Valid @RequestBody FindIdTokenVerifyRequest request) {
//        User user = authUseCase.tokenVerifyForFindId(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                FindIdTokenVerifyResponse.from(user),
//                "아아디 찾기 인증 토큰이 일치합니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 토큰 리프레쉬
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshTokenResponse>> refreshToken(HttpServletRequest request, HttpServletResponse response) {
//        Map<String, String> tokens = authUseCase.refreshToken(request, response);
//        return ResponseEntity.ok(ApiResponse.success(
//                ReturnTokens.from(tokens),
//                "message": "토큰 재발급을 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }
}