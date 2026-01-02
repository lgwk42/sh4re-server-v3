package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.auth.exception.notfound.TenantIdNotFoundException;
import com.process.sh4re.domain.auth.policy.SignUpPolicy;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.school.repository.SchoolRepository;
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
    private final SchoolRepository schoolRepository;
    private final SignUpPolicy signUpPolicy;

    // 회원가입
    @Transactional
    public void signUp(SignUpData.Command command) {
        signUpPolicy.verifyAll(command);

        School school = schoolRepository.findSchoolByTenantId(command.tenantId())
                .orElseThrow(TenantIdNotFoundException::new);

        User user = User.builder()
                .username(command.username())
                .password(command.password())
                .email(command.email())
                .name(command.name())
                .admissionYear(LocalDateTime.now().getYear())
                .schoolId(school.getId())
                .build();

        userRepository.save(user);
    }
}
