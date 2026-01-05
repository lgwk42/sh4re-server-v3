package com.process.sh4re.domain.auth.application.usecase;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.auth.application.mapper.SignUpDataMapper;
import com.process.sh4re.domain.auth.policy.SignUpPolicy;
import com.process.sh4re.domain.school.domain.School;
import com.process.sh4re.domain.school.repository.SchoolRepository;
import com.process.sh4re.domain.user.application.data.GetOrCreateClassInfoData;
import com.process.sh4re.domain.user.application.usecase.GetOrCreateClassInfoUseCase;
import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.ClassInfoRepository;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;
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
    private final StudentInfoRepository studentInfoRepository;
    private final SchoolRepository schoolRepository;
    private final SignUpPolicy signUpPolicy;
    private final PasswordEncoder passwordEncoder;
    private final GetOrCreateClassInfoUseCase getOrCreateClassInfoUseCase;

    // 회원가입
    @Transactional
    public SignUpData.Result signUp(SignUpData.Command command) {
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

        ClassInfo classInfo = getOrCreateClassInfoUseCase.execute(
            GetOrCreateClassInfoData.Command.builder()
                .year(LocalDateTime.now().getYear())
                .grade(command.grade())
                .classNumber(command.classNumber())
                .build()
        ).classInfo();

        StudentInfo studentInfo = StudentInfo.builder()
            .grade(command.grade())
            .classInfo(classInfo)
            .studentNumber(command.studentNumber())
            .user(user)
            .year(LocalDateTime.now().getYear())
            .build();

        studentInfoRepository.save(studentInfo);

        return SignUpDataMapper.toResult(user);
    }
}
