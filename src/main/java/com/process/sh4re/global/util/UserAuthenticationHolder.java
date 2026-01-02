package com.process.sh4re.global.util;

import com.process.sh4re.domain.user.domain.entity.User;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import com.process.sh4re.domain.auth.infrastructure.principal.UserPrincipal;

@Component
public class UserAuthenticationHolder {
    public User current() {
        return ((UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
    }
}
