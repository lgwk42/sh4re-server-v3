package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.auth.domain.entity.UserRefreshToken;
import com.process.sh4re.domain.auth.domain.enums.TokenStatus;
import com.process.sh4re.domain.auth.exception.unauthorized.JwtExpiredAuthenticationException;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenExpiredException;
import com.process.sh4re.domain.auth.exception.unauthorized.TokenInvalidException;
import com.process.sh4re.domain.auth.infrastructure.security.jwt.JwtTokenProvider;
import com.process.sh4re.domain.auth.repository.UserRefreshTokenRepository;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RefreshUseCase {
    private final UserRefreshTokenRepository userRefreshTokenRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;

    // 리프레쉬
    public void refresh(Actor actor) {
        UserRefreshToken refreshToken = userRefreshTokenRepository
                .findById(actor.userId())
                .orElseThrow(TokenExpiredException::new);

        TokenStatus status = jwtTokenProvider.validateToken(refreshToken.getUserRefreshToken());
        if (status == TokenStatus.EXPIRED) {
            throw new TokenExpiredException();
        } else if (status == TokenStatus.INVALID) {
            throw new TokenInvalidException();
        }

        User user = userRepository.findById(actor.userId())
                .orElseThrow(UserNotFoundException::new);

        String tenantId = TenantContext.get();

        String accessToken = jwtTokenProvider.generateAccessToken(user, tenantId);

        refreshToken.setUserRefreshToken(accessToken);
        userRefreshTokenRepository.save(refreshToken);
    }
}
