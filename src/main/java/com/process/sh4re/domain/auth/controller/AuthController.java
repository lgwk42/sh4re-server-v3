package com.process.sh4re.domain.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import com.process.sh4re.common.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import com.process.sh4re.dto.auth.RegisterResponse;
import com.process.sh4re.dto.auth.login.LoginReq;
import com.process.sh4re.dto.auth.login.LoginRes;
import com.process.sh4re.dto.auth.refreshToken.RefreshTokenRes;
import com.process.sh4re.dto.auth.register.RegisterReq;
import com.process.sh4re.dto.auth.resetPassword.ResetPasswordReq;
import com.process.sh4re.domain.auth.usecase.AuthService;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginRes>> login(@Valid @RequestBody LoginReq loginRequest, HttpServletResponse response) {
        LoginRes loginResponse = authService.login(loginRequest, response);
        return ResponseEntity.ok(ApiResponse.success(loginResponse));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterResponse>> registerUser(@Valid @RequestBody RegisterReq registerRequest) {
        RegisterResponse response = authService.registerUser(registerRequest);
        return ResponseEntity.created(URI.create("/api/v1/users/" + response.userId()))
            .body(ApiResponse.success(response));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordReq resetPasswordReq) {
        authService.resetPassword(resetPasswordReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<RefreshTokenRes>> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        RefreshTokenRes refreshResponse = authService.refreshToken(request, response);
        return ResponseEntity.ok(ApiResponse.success(refreshResponse));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal UserDetails userDetails) {
        authService.logout(userDetails);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}