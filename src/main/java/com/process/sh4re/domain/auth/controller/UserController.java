package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.dto.SetThemeRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.auth.dto.GetMyInfoResponse;
import com.process.sh4re.domain.auth.usecase.UserUseCase;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserUseCase userUseCase;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<GetMyInfoResponse>> getMyInfo() {
        GetMyInfoResponse response = userUseCase.getMyInfo();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/theme")
    public ResponseEntity<ApiResponse<Void>> setTheme(@Valid @RequestBody SetThemeRequest setThemeReq) {
        userUseCase.setTheme(setThemeReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}