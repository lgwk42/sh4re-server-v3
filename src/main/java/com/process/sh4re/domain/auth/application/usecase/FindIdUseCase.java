package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SendEmailCommand;
import com.process.sh4re.domain.auth.application.data.VerifyCodeForFindIdCommand;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForFindIdCommand;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindIdUseCase {
    private final UserRepository userRepository;

    // 이메일 전송
    public void sendEmailForFindId(SendEmailCommand command) {

    }

    // 코드 인증
    public void verifyCodeForFindId(VerifyCodeForFindIdCommand command) {

    }

    // 토큰 인증
    public void verifyTokenForFindId(VerifyTokenForFindIdCommand command) {

    }
}
