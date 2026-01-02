package com.process.sh4re.domain.auth.domain.actor;

import com.process.sh4re.domain.user.domain.enums.Role;

public class Actor {
  private final Long userId;
  private final Role role;

  public Actor(Long userId, Role role) {
    this.userId = userId;
    this.role = role;
  }

  public Long userId() {
    return userId;
  }

  public Role role() {
    return role;
  }

  public boolean isStudent() {
    return role == Role.STUDENT;
  }

  public boolean isTeacher() {
    return role == Role.TEACHER;
  }
}
