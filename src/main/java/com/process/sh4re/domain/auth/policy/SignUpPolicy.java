package com.process.sh4re.domain.auth.policy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignUpPolicy {
    private final UsernamePolicy usernamePolicy;
    private final UserPasswordPolicy userPasswordPolicy;
    private final EmailPolicy emailPolicy;
}
