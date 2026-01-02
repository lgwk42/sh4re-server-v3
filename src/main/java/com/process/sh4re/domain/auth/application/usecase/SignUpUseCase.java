package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.auth.policy.SignUpPolicy;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SignUpUseCase {
    private final UserRepository userRepository;
    private final SignUpPolicy signUpPolicy;

    // 회원가입
    @Transactional
    public void signUp(SignUpData.Command command) {
        signUpPolicy.verifyAll(command);

        User user = User.builder()
                .username(command.username())
                .password(command.password())
                .email(command.email())
                .name(command.name())
                .admissionYear(LocalDateTime.now().getYear())
                // NPE 방지용으로 0을 넣었지만 수정 필요
                .schoolId(0L)
                .build();

        userRepository.save(user);
    }
}
