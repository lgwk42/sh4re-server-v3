package com.process.sh4re.domain.code.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.exception.CodeAccessForbiddenException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeAccessPolicy {

    // 코드 작성자만 수정 가능
    public void assertCanUpdate(Actor actor, Code code) {
        if (!code.isOwner(actor.userId())) {
            throw new CodeAccessForbiddenException();
        }
    }

    // 코드 작성자만 삭제 가능
    public void assertCanDelete(Actor actor, Code code) {
        if (!code.isOwner(actor.userId())) {
            throw new CodeAccessForbiddenException();
        }
    }

    /**
     * 코드 조회 권한 확인
     * 교사: 모든 코드 조회 가능
     * 학생: 숨김 처리되지 않은 코드만 조회 가능, 또는 본인이 작성한 코드
     */
    public void assertCanView(Actor actor, Code code) {
        // 교사는 모든 코드 조회 가능
        if (actor.isTeacher()) {
            return;
        }

        // 학생이면서 본인이 작성한 코드는 조회 가능
        if (code.isOwner(actor.userId())) {
            return;
        }

        // 학생이고 본인 코드가 아닌 경우, 숨김 처리된 코드는 볼 수 없음
        if (code.getIsHidden()) {
            throw new CodeAccessForbiddenException();
        }
    }

    // 교사만 삭제 가능
    public void assertCanDeleteByTeacher(Actor actor) {
        if (!actor.isTeacher()) {
            throw new CodeAccessForbiddenException();
        }
    }

    // 교사만 코드 숨김 처리 가능
    public void assertCanHideByTeacher(Actor actor) {
        if (!actor.isTeacher()) {
            throw new CodeAccessForbiddenException();
        }
    }
}
