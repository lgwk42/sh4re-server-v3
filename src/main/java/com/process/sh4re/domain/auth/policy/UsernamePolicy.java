package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.conflict.AlreadyUsingUsernameException;
import com.process.sh4re.domain.auth.exception.notfound.UsernameNotFoundException;
import com.process.sh4re.domain.auth.exception.badrequest.WrongUsernameFormatException;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
@RequiredArgsConstructor
public class UsernamePolicy {
    private final UserRepository userRepository;

    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[a-z][a-z0-9]{3,19}$");

    // 형식이 맞는지 확인
    public void verifyForm(String username) {
        if (username == null || !USERNAME_PATTERN.matcher(username).matches()) {
            throw new WrongUsernameFormatException();
        }
    }

    // 존재하는지 확인 - 존재하면 패스
    public void ensureExists(String username) {
        if (!userRepository.existsUserByUsername(username)) {
            throw new AlreadyUsingUsernameException();
        }
    }

    // 존재하는지 확인 - 존재하지 않으면 패스
    public void ensureNotExists(String username) {
        if (userRepository.existsUserByUsername(username)) {
            throw new UsernameNotFoundException();
        }
    }
}
