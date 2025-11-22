package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.auth.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.process.sh4re.global.dto.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.process.sh4re.domain.auth.usecase.AuthUseCase;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthUseCase authUseCase;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<RegisterResponse>> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        authUseCase.registerUser(registerRequest);
        return ResponseEntity.ok(ApiResponse.success("회원가입을 완료했습니다.", HttpStatus.OK));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest, HttpServletResponse response) {
        LoginResponse loginResponse = authUseCase.login(loginRequest, response);
        return ResponseEntity.ok(ApiResponse.success(loginResponse, "로그인을 성공했습니다.", 200));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordRequest resetPasswordReq) {
        authUseCase.resetPassword(resetPasswordReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshTokenResponse>> refreshToken(HttpServletRequest request, HttpServletResponse response) {
//        UserRefreshToken token = authUseCase.refreshToken(request, response);
//        return ResponseEntity.ok(ApiResponse.success(RegisterResponse.from(token)));
        return null;
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal UserDetails userDetails) {
        authUseCase.logout(userDetails);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}