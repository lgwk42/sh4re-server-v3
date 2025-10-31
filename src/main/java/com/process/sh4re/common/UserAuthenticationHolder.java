package com.process.sh4re.common;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import com.process.sh4re.domain1.main.User;
import com.process.sh4re.security.UserPrincipal;

@Component
public class UserAuthenticationHolder {
  public User current() {
    return ((UserPrincipal)SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
  }
}
