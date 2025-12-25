package com.process.sh4re.domain.auth.presentation;

import com.process.sh4re.domain.auth.application.data.SignupData;
import com.process.sh4re.domain.auth.application.usecase.SignupUseCase;
import com.process.sh4re.domain.auth.presentation.dto.SignupDto;
import com.process.sh4re.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final SignupUseCase signupUseCase;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Void>> signup(
            @Valid @RequestBody SignupDto.Request request
    ) {
        SignupData.Command command = request.toCommand();
        signupUseCase.signup(command);

        return ResponseEntity
                .created(URI.create("api/auth/signup"))
                .body(ApiResponse.success("회원가입을 완료했습니다.", HttpStatus.CREATED)
        );
    }
}