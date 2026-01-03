package com.process.sh4re.domain.assignment.policy;

import com.process.sh4re.domain.assignment.exception.forbidden.NotProperRoleException;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class CheckStudentPolicy {
    // STUDENT이면 패스
    public void check(Actor actor) {
        if (!actor.role().equals(Role.STUDENT)) {
            throw new NotProperRoleException();
        }
    }
}
