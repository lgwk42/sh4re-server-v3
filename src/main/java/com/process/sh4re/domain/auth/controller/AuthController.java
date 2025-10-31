package com.process.sh4re.domain.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import com.process.sh4re.global.dto.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import com.process.sh4re.domain.auth.dto.RegisterResponse;
import com.process.sh4re.domain.auth.dto.LoginReq;
import com.process.sh4re.domain.auth.dto.LoginRes;
import com.process.sh4re.domain.auth.dto.RefreshTokenRes;
import com.process.sh4re.domain.auth.dto.RegisterReq;
import com.process.sh4re.domain.auth.dto.ResetPasswordReq;
import com.process.sh4re.domain.auth.usecase.AuthUseCase;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthUseCase authUseCase;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginRes>> login(@Valid @RequestBody LoginReq loginRequest, HttpServletResponse response) {
        LoginRes loginResponse = authUseCase.login(loginRequest, response);
        return ResponseEntity.ok(ApiResponse.success(loginResponse));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterResponse>> registerUser(@Valid @RequestBody RegisterReq registerRequest) {
        RegisterResponse response = authUseCase.registerUser(registerRequest);
        return ResponseEntity.created(URI.create("/api/v1/users/" + response.userId()))
            .body(ApiResponse.success(response));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordReq resetPasswordReq) {
        authUseCase.resetPassword(resetPasswordReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshTokenRes>> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        RefreshTokenRes refreshResponse = authUseCase.refreshToken(request, response);
        return ResponseEntity.ok(ApiResponse.success(refreshResponse));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal UserDetails userDetails) {
        authUseCase.logout(userDetails);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}