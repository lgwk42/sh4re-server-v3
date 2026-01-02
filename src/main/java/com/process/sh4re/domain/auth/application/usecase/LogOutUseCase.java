package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.domain.entity.UserRefreshToken;
import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import com.process.sh4re.domain.auth.infrastructure.security.jwt.JwtUtil;
import com.process.sh4re.domain.auth.repository.UserRefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LogOutUseCase {
    private final UserRefreshTokenRepository userRefreshTokenRepository;

    // 로그아웃
    public void logOut() {
        AuthUser loginUser = JwtUtil.getLoggedInUser();

        userRefreshTokenRepository.deleteUserRefreshTokenById(loginUser.userId());
    }
}
