package com.process.sh4re.domain.code.policy;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.code.domain.entity.Comment;
import com.process.sh4re.domain.code.exception.CommentAccessForbiddenException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CommentAccessPolicy {

    // 댓글 작성자만 수정 가능
    public void assertCanUpdate(Actor actor, Comment comment) {
        if (!comment.isOwner(actor.userId())) {
            throw new CommentAccessForbiddenException();
        }
    }

    /**
     * 교사: 모든 댓글 삭제 가능
     * 학생: 본인이 작성한 댓글만 삭제 가능
     */
    public void assertCanDelete(Actor actor, Comment comment) {
        // 교사는 모든 댓글 삭제 가능
        if (actor.isTeacher()) {
            return;
        }

        // 학생은 본인이 작성한 댓글만 삭제 가능
        if (!comment.isOwner(actor.userId())) {
            throw new CommentAccessForbiddenException();
        }
    }
}
