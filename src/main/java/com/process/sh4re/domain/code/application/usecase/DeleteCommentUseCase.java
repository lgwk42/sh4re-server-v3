package com.process.sh4re.domain.code.application.usecase;

import org.springframework.stereotype.Component;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.application.mapper.DeleteCommentDataMapper;
import com.process.sh4re.domain.code.domain.entity.Code;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DeleteCommentUseCase {
    private final DeleteCommentDataMapper deleteCommentDataMapper;

    public DeleteCommentData.DeleteCommentResult deleteComment(DeleteCommentData.DeleteCommentCommand command) {
        // logic
        Code deletedCode = Code.builder().build();
        return deleteCommentDataMapper.toResult(deletedCode);
    }
}
