package com.process.sh4re.domain.auth.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.common.ApiResponse;
import com.process.sh4re.dto.user.getMyInfo.GetMyInfoRes;
import com.process.sh4re.dto.user.setTheme.SetThemeReq;
import com.process.sh4re.domain.auth.usecase.UserService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
  private final UserService userService;

  @GetMapping("/me")
  public ResponseEntity<ApiResponse<GetMyInfoRes>> getMyInfo() {
    GetMyInfoRes response = userService.getMyInfo();
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping("/theme")
  public ResponseEntity<ApiResponse<Void>> setTheme(@Valid @RequestBody SetThemeReq setThemeReq) {
    userService.setTheme(setThemeReq);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}