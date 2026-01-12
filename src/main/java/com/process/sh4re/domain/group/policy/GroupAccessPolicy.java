package com.process.sh4re.domain.group.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.domain.entity.Group;
import com.process.sh4re.domain.group.exception.GroupAccessDeniedException;
import org.springframework.stereotype.Component;

@Component
public class GroupAccessPolicy {
    // 그룹의 소유자만 수정/삭제 가능
    public void assertCanModify(Actor actor, Group group) {
        if (!actor.isTeacher() || !groupOwnerIdEquals(actor, group)) {
            throw new GroupAccessDeniedException();
        }
    }

    private boolean groupOwnerIdEquals(Actor actor, Group group) {
        return group.getOwner() != null && group.getOwner().getId().equals(actor.userId());
    }

    public boolean isTeacher(Actor actor) {
        return (actor.isTeacher());
    }
}
