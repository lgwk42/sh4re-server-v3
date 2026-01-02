package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongNameFormatException;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class NamePolicy {
    private static final int MAX_LENGTH = 30;
    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[가-힣a-zA-Z ]+$");

    public void verifyForm(String name) {
        if (name == null) {
            throw new WrongNameFormatException();
        }

        String normalized = name.trim();

        if (normalized.isEmpty()
                || normalized.length() > MAX_LENGTH
                || !NAME_PATTERN.matcher(normalized).matches()) {
            throw new WrongNameFormatException();
        }
    }
}
