package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpCommand;
import com.process.sh4re.domain.auth.application.data.SignUpResult;
import com.process.sh4re.domain.auth.application.mapper.SignUpDataMapper;
import com.process.sh4re.domain.auth.policy.SignUpPolicy;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.school.repository.SchoolRepository;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserInfoRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SignUpUseCase {
    private final UserRepository userRepository;
    private final UserInfoRepository userInfoRepository;
    private final SchoolRepository schoolRepository;
    private final SignUpPolicy signUpPolicy;
    private final PasswordEncoder passwordEncoder;

    // 회원가입
    @Transactional
    public SignUpResult signUp(SignUpCommand command) {
        signUpPolicy.verify(command);

        School school = schoolRepository.findAll().get(0);

        User user = User.builder()
                .username(command.username())
                .password(passwordEncoder.encode(command.password()))
                .email(command.email())
                .name(command.name())
                .admissionYear(LocalDateTime.now().getYear())
                .school(school)
                .build();

        userRepository.save(user);

        UserInfo userInfo = UserInfo.builder()
            .grade(command.grade())
            .classNumber(command.classNumber())
            .studentNumber(command.studentNumber())
            .user(user)
            .year(LocalDateTime.now().getYear())
            .build();

        userInfoRepository.save(userInfo);

        return SignUpDataMapper.toResult(user);
    }
}
