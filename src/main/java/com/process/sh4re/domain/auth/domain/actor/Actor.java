package com.process.sh4re.domain.auth.domain.actor;

import com.process.sh4re.domain.user.domain.enums.Role;

public record Actor(
        Long userId,
        Role role
) {

  public boolean isStudent() {
    return role == Role.STUDENT;
  }

  public boolean isTeacher() {
    return role == Role.TEACHER;
  }

}
