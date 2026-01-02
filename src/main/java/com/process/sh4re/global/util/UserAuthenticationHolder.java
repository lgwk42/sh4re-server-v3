package com.process.sh4re.global.util;

import com.process.sh4re.domain.auth.infrastructure.principal.AuthUser;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class UserAuthenticationHolder {
    public AuthUser current() {
        return ((AuthUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal());
    }
}
