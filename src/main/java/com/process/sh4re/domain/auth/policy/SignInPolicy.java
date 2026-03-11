package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.application.data.SignInCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignInPolicy {
    private final UsernamePolicy usernamePolicy;
    private final PasswordPolicy passwordPolicy;

    public void verify(SignInCommand command) {
        usernamePolicy.verifyForm(command.username());
        passwordPolicy.verifyForm(command.password());

        usernamePolicy.ensureExists(command.username());
    }
}
