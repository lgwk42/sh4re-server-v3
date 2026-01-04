package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongEmailFormatException;
import com.process.sh4re.domain.auth.exception.conflict.AlreadyUsingEmailException;
import com.process.sh4re.domain.auth.exception.notfound.EmailNotFoundException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class EmailPolicy {
    private final UserRepository userRepository;

    private static final int MAX_LENGTH = 320;

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    // 이메일 형식 검증 (DTO에서 NotBlank 보장됨)
    public void verifyForm(String email) {
        if (email.length() > MAX_LENGTH
                || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new WrongEmailFormatException();
        }
    }

    public void ensureExists(String email) {
        if (!userRepository.existsUserByEmail(email)) {
            throw new EmailNotFoundException();
        }
    }

    public void ensureNotExists(String email) {
        if (userRepository.existsUserByEmail(email)) {
            throw new AlreadyUsingEmailException();
        }
    }
}
