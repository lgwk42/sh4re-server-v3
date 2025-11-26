package com.process.sh4re.domain.auth.controller;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.auth.dto.GetMyInfoResponse;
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
import com.process.sh4re.domain.auth.usecase.UserUseCase;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    // 해당 함수 호출
    private final UserUseCase userUseCase;

    // 유저 테마 변경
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

    // 현재 유저 정보 조회
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<GetMyInfoResponse>> getUserInfo () {
//        Map<User, ClassPlacement> response = userUseCase.getMyInfo();
//        return ResponseEntity.ok(ApiResponse.success(
//                GetMyInfoResponse.from(response),
//                "본인 조회를 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 다른 유저 조회
    @GetMapping("/others/{id}")
    public ResponseEntity<ApiResponse<GetMyInfoResponse>> getOtherUserInfo (@PathVariable Long id) {
//        Map<User, ClassPlacement> response = userUseCase.getUserInfo(id);
//        return ResponseEntity.ok(ApiResponse.success(
//                GetMyInfoResponse.from(response),
//                "사용자 프로필 조회를 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }

    // 회원 탈퇴
    @DeleteMapping("/me")
    public ResponseEntity<ApiResponse<Void>> removeUserInfo () {
//        userUseCase.resignUser();
//        return ResponseEntity.ok(ApiResponse.success(
//                "회원 탈퇴를 성공했습니다.",
//                HttpStatus.OK
//        ));
        return null;
    }
}