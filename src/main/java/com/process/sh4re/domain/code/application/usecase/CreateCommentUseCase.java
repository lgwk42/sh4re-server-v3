package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.mapper.CreateCommentDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;
import com.process.sh4re.domain.code.domain.entity.Comment;
import com.process.sh4re.domain.code.exception.CodeNotFoundException;
import com.process.sh4re.domain.code.policy.CodeAccessPolicy;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.code.repository.CommentRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class CreateCommentUseCase {
    private final CreateCommentDataMapper createCommentDataMapper;
    private final CodeRepository codeRepository;
    private final CommentRepository commentRepository;
    private final CodeAccessPolicy codeAccessPolicy;
    private final UserRepository userRepository;

    public CreateCommentData.Result execute(CreateCommentData.Command command) {
        // Code 조회
        Code code = codeRepository.findById(command.codeId())
                .orElseThrow(CodeNotFoundException::new);

        // Code 조회 권한 확인 (댓글을 달려면 코드를 볼 수 있어야 함)
        codeAccessPolicy.assertCanView(command.actor(), code);

        // 입력값 trim 처리
        String content = command.content().trim();

        // Comment 생성
        Comment comment = Comment.builder()
                .content(content)
                .code(code)
                .user(userRepository.getReferenceById(command.actor().userId()))
                .build();

        Comment savedComment = commentRepository.save(comment);
        return createCommentDataMapper.toResult(savedComment);
    }
}
