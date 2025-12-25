package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SendEmailFromResetPasswordData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResetPasswordUseCase {
    private final UserRepository userRepository;

    // 이메일 전송
    public void sendEmailForResetPassword(SendEmailFromResetPasswordData.Command command) {

    }
}
