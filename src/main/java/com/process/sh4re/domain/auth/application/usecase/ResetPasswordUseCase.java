package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SendEmailData;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForResetPasswordData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResetPasswordUseCase {
    private final UserRepository userRepository;

    // 이메일 전송
    public void sendEmailForResetPassword(SendEmailData.Command command) {

    }

    // 토큰 인증
    public void verifyTokenForResetPassword(VerifyTokenForResetPasswordData.Command command) {

    }
}
