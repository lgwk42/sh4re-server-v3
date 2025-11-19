package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.auth.dto.SetThemeRequest;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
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

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserUseCase userUseCase;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<GetMyInfoResponse>> getMyInfo() {
        Map<User, ClassPlacement> response = userUseCase.getMyInfo();
        return ResponseEntity.ok(ApiResponse.success(GetMyInfoResponse.from(response)));
    }

    @PostMapping("/theme")
    public ResponseEntity<ApiResponse<Void>> setTheme(@Valid @RequestBody SetThemeRequest setThemeReq) {
        userUseCase.setUserTheme(setThemeReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}