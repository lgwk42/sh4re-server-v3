package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongUserPasswordFormatException;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class UserPasswordPolicy {
    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*])[A-Za-z\\d!@#$%^&*]{8,32}$");

    // 형식이 맞는지 확인
    public void verifyForm(String password) {
        if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
            throw new WrongUserPasswordFormatException();
        }
    }
}
