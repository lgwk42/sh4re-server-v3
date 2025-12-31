package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SendEmailData;
import com.process.sh4re.domain.auth.application.data.VerifyCodeForFindIdData;
import com.process.sh4re.domain.auth.application.data.VerifyTokenForFindIdData;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindIdUseCase {
    private final UserRepository userRepository;

    // 이메일 전송
    public void sendEmailForFindId(SendEmailData.Command command) {

    }

    // 코드 인증
    public void verifyCodeForFindId(VerifyCodeForFindIdData.Command command) {

    }

    // 토큰 인증
    public void verifyTokenForFindId(VerifyTokenForFindIdData.Command command) {

    }
}
