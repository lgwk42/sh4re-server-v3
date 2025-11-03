package com.process.sh4re.domain.auth.usecase;

import java.util.Date;
import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.domain.auth.domain.UserRefreshToken;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.exception.AuthException;
import com.process.sh4re.domain.auth.repository.RefreshTokenRepository;

@Service
@RequiredArgsConstructor
@Transactional(transactionManager = "mainTransactionManager")
public class RefreshTokenUseCase {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    public void saveOrUpdateRefreshToken(String username, String refreshToken) {
        Optional<UserRefreshToken> tokenOpt = refreshTokenRepository.findByUsername(username);
        long now = System.currentTimeMillis();
        Date expiryDate = new Date(now + refreshTokenExpiration);
        UserRefreshToken token;
        if (tokenOpt.isPresent()) {
            token = tokenOpt.get();
            token.setRefreshToken(refreshToken);
            token.setExpiryDate(expiryDate);
        } else {
            token = new UserRefreshToken(username, refreshToken, expiryDate);
        }
        refreshTokenRepository.save(token);
    }

    public boolean isRefreshTokenValid(String username, String refreshToken) {
        return refreshTokenRepository.findByUsername(username)
                .filter(t -> t.getRefreshToken().equals(refreshToken))
                .filter(t -> t.getExpiryDate().after(new Date()))
                .isPresent();
    }

    public void deleteByUsername(String username) {
        Optional<UserRefreshToken> tokenOpt = refreshTokenRepository.findByUsername(username);
        if (tokenOpt.isEmpty()) throw AuthException.of(AuthStatusCode.ALREADY_LOGGED_OUT_USER);
        else {
            refreshTokenRepository.deleteByUsername(username);
        }
    }
}