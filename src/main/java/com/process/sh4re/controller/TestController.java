package com.process.sh4re.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.process.sh4re.common.ApiResponse;
import com.process.sh4re.security.UserPrincipal;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {

    @GetMapping("/public")
    public ResponseEntity<ApiResponse<Map<String, Object>>> publicEndpoint() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Public endpoint - accessible to everyone");
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/student")
    public ResponseEntity<ApiResponse<Map<String, Object>>> studentEndpoint(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User endpoint - accessible to authenticated users");
        response.put("user", userPrincipal.getUsername());
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/teacher")
    public ResponseEntity<ApiResponse<Map<String, Object>>> teacherEndpoint(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Teacher endpoint - accessible to teachers only");
        response.put("user", userPrincipal.getUsername());
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}