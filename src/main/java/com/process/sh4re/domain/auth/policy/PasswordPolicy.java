package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongPasswordFormatException;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class PasswordPolicy {
    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 32;

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*])[A-Za-z\\d!@#$%^&*]+$");

    // 형식이 맞는지 확인
    public void verifyForm(String password) {
        int length = password.length();

        if (length < MIN_LENGTH || length > MAX_LENGTH) {
            throw new WrongPasswordFormatException();
        }

        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            throw new WrongPasswordFormatException();
        }
    }
}
