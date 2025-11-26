package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.auth.dto.SetThemeRequest;
import com.process.sh4re.domain.auth.dto.ThemeRequest;
import com.process.sh4re.domain.auth.dto.ThemeResponse;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.process.sh4re.global.dto.ApiResponse;
import com.process.sh4re.domain.auth.dto.GetMyInfoResponse;
import com.process.sh4re.domain.auth.usecase.UserUseCase;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserUseCase userUseCase;

    @PatchMapping("/theme")
    public ResponseEntity<ApiResponse<ThemeResponse>> changeTheme(@RequestBody ThemeRequest request) {
//        User user = userUseCase.changeUserTheme(request);
//        return ResponseEntity.ok(ApiResponse.success(
//                ThemeResponse.from(user),
//                "테마 변경을 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    @PostMapping("/theme")
    public ResponseEntity<ApiResponse<Void>> setTheme(@Valid @RequestBody SetThemeRequest setThemeReq) {
        userUseCase.setUserTheme(setThemeReq);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}