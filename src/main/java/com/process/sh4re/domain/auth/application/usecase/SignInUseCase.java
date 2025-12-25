package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignInData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignInUseCase {
    private final UserRepository userRepository;

    // 로그인
    public SignInData.Result signIn(SignInData.Command command) {
        return SignInData.Result.builder()
                .build();
    }
}
