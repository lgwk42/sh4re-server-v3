package com.process.sh4re.domain.auth.infrastructure.principal;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.enums.Role;

public record AuthUser(
    Long userId,
    Role role
) {
  public Actor toActor() {
    return new Actor(userId, role);
  }
}

