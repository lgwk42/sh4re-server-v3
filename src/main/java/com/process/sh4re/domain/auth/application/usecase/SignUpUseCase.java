package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.auth.application.mapper.SignUpDataMapper;
import com.process.sh4re.domain.auth.exception.notfound.TenantIdNotFoundException;
import com.process.sh4re.domain.auth.policy.SignUpPolicy;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.school.repository.SchoolRepository;
import com.process.sh4re.domain.user.domain.entity.ClassPlacement;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.ClassPlacementRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SignUpUseCase {
    private final UserRepository userRepository;
    private final ClassPlacementRepository classPlacementRepository;
    private final SchoolRepository schoolRepository;
    private final SignUpPolicy signUpPolicy;

    // 회원가입
    @Transactional
    public SignUpData.Result signUp(SignUpData.Command command) {
        signUpPolicy.verify(command);

        School school = schoolRepository.findAll().get(0);

        User user = User.builder()
                .username(command.username())
                .password(command.password())
                .email(command.email())
                .name(command.name())
                .admissionYear(LocalDateTime.now().getYear())
                .schoolId(school.getId())
                .build();

        ClassPlacement classPlacement = ClassPlacement.builder()
            .grade(command.grade())
            .classNumber(command.classNumber())
            .studentNumber(command.studentNumber())
            .user(user)
            .year(LocalDateTime.now().getYear() - 1911)
            .build();

        classPlacementRepository.save(classPlacement);
        userRepository.save(user);

        return SignUpDataMapper.toResult(user);
    }
}
