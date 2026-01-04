package com.process.sh4re.domain.user.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.common.exception.PermissionDeniedException;
import org.springframework.stereotype.Component;

@Component
public class UserManagementPolicy {

    private UserManagementPolicy() {}

    public void canRead(Actor actor) {
        if(actor.isTeacher()) return;
        throw new PermissionDeniedException();
    }

    public void canWrite(Actor actor) {
        if(actor.isTeacher()) return;
        throw new PermissionDeniedException();
    }
}
