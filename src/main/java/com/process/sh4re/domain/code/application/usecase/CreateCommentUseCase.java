package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.mapper.CreateCommentDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.code.domain.Comment;
import com.process.sh4re.domain.code.repository.CodeRepository;
import com.process.sh4re.domain.code.repository.CommentRepository;
import com.process.sh4re.domain.code.statuscode.CodeStatusCode;
import com.process.sh4re.global.exception.CodeException;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateCommentUseCase {

    private final CreateCommentDataMapper createCommentDataMapper;

    public CreateCommentData.CreateCommentResult createComment(CreateCommentData.CreateCommentCommand command) {
        Comment savedComment = new Comment();

        return createCommentDataMapper.toResult(savedComment);
    }
}
