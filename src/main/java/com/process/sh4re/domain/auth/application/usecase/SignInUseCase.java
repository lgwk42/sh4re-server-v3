package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignInData;
import com.process.sh4re.domain.auth.exception.unauthorized.InvalidCredentialsException;
import com.process.sh4re.domain.auth.policy.SignInPolicy;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.UserNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignInUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SignInPolicy signInPolicy;

    // 로그인
    public SignInData.Result signIn(SignInData.Command command) {
        signInPolicy.verify(command);

        User user = userRepository.findUserByUsername(command.username()).orElseThrow(UserNotFoundException::new);

        if(!passwordEncoder.matches(command.password(), user.getPassword())) throw new InvalidCredentialsException();



        return SignInData.Result.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole())
                .theme(user.getTheme())
                .build();
    }
}
