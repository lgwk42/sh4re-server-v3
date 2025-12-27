package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.application.mapper.CreateCommentDataMapper;
import com.process.sh4re.domain.code.domain.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCommentUseCase {

    private final CreateCommentDataMapper createCommentDataMapper;

    public CreateCommentData.CreateCommentResult createComment(CreateCommentData.CreateCommentCommand command) {
        Comment savedComment = new Comment();

        return createCommentDataMapper.toResult(savedComment);
    }
}
