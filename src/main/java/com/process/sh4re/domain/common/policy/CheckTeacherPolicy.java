package com.process.sh4re.domain.common.policy;

import com.process.sh4re.domain.assignment.exception.forbidden.NotProperRoleException;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class CheckTeacherPolicy {
    // TEACHER이면 패스
    public void check(Actor actor) {
        if (!actor.role().equals(Role.TEACHER)) {
            throw new NotProperRoleException();
        }
    }
}
