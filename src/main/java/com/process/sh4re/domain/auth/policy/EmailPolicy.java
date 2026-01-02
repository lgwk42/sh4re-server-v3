package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongUserEmailFormatException;
import com.process.sh4re.domain.auth.exception.conflict.AlreadyUsingUserEmailException;
import com.process.sh4re.domain.auth.exception.notfound.UserEmailNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class EmailPolicy {

    private final UserRepository userRepository;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    // 이메일 형식 검증
    public void verifyForm(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new WrongUserEmailFormatException();
        }
    }

    // 이메일 존재 확인 - 존재하면 패스
    public void ensureExists(String email) {
        if (!userRepository.existsUserByEmail(email)) {
            throw new UserEmailNotFoundException();
        }
    }

    // 이메일 존재 확인 - 존재하지 않으면 패스
    public void ensureNotExists(String email) {
        if (userRepository.existsUserByEmail(email)) {
            throw new AlreadyUsingUserEmailException();
        }
    }
}
