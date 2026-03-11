package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SendEmailCommand;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForResetPasswordCommand;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResetPasswordUseCase {
    private final UserRepository userRepository;

    // 이메일 전송
    public void sendEmailForResetPassword(SendEmailCommand command) {

    }

    // 토큰 인증
    public void verifyTokenForResetPassword(VerifyTokenForResetPasswordCommand command) {

    }
}
