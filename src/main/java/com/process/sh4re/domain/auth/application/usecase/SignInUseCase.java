package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignInCommand;
import com.process.sh4re.domain.auth.application.data.SignInResult;
import com.process.sh4re.domain.auth.exception.unauthorized.InvalidCredentialsException;
import com.process.sh4re.domain.auth.infrastructure.security.jwt.JwtTokenProvider;
import com.process.sh4re.domain.auth.policy.SignInPolicy;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import com.process.sh4re.global.infrastructure.multitenancy.context.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignInUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SignInPolicy signInPolicy;
    private final JwtTokenProvider jwtTokenProvider;

    // 로그인
    public SignInResult signIn(SignInCommand command) {
        signInPolicy.verify(command);

        String tenantId = TenantContext.get();
        User user = userRepository.findUserByUsername(command.username()).orElseThrow(UserNotFoundException::new);

        if(!passwordEncoder.matches(command.password(), user.getPassword())) throw new InvalidCredentialsException();

        String accessToken = jwtTokenProvider.generateAccessToken(user, tenantId);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user, tenantId);

        return SignInResult.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole())
                .theme(user.getTheme())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
