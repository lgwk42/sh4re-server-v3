package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.application.mapper.DeleteCommentDataMapper;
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
public class DeleteCommentUseCase {
    private final DeleteCommentDataMapper deleteCommentDataMapper;
    private final CommentRepository commentRepository;
    private final CommentAccessPolicy commentAccessPolicy;

    public DeleteCommentData.Result execute(DeleteCommentData.Command command) {
        // Comment 조회
        Comment comment = commentRepository.findById(command.commentId())
                .orElseThrow(CommentNotFoundException::new);

        // 인가 검증
        commentAccessPolicy.assertCanDelete(command.actor(), comment);

        // 삭제
        commentRepository.delete(comment);

        return deleteCommentDataMapper.toResult(comment);
    }
}
