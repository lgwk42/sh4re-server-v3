package com.process.sh4re.global.util;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.global.security.UserPrincipal;

@Component
public class UserAuthenticationHolder {
    public User current() {
        return ((UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
    }
}
