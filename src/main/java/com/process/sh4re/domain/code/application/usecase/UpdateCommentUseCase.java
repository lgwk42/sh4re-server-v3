package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.UpdateCommentData;
import com.process.sh4re.domain.code.application.mapper.UpdateCommentDataMapper;
import com.process.sh4re.domain.code.domain.entity.Comment;
import com.process.sh4re.domain.code.exception.CommentNotFoundException;
import com.process.sh4re.domain.code.policy.CommentAccessPolicy;
import com.process.sh4re.domain.code.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class UpdateCommentUseCase {
    private final UpdateCommentDataMapper updateCommentDataMapper;
    private final CommentRepository commentRepository;
    private final CommentAccessPolicy commentAccessPolicy;

    public UpdateCommentData.Result execute(UpdateCommentData.Command command) {
        // Comment 조회
        Comment comment = commentRepository.findById(command.commentId())
                .orElseThrow(CommentNotFoundException::new);

        // 인가 검증
        commentAccessPolicy.assertCanUpdate(command.actor(), comment);

        // 입력값 trim 처리
        String content = command.content().trim();

        // 수정
        comment.updateContent(content);

        Comment updatedComment = commentRepository.save(comment);
        return updateCommentDataMapper.toResult(updatedComment);
    }
}
