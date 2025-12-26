package com.process.sh4re.domain.code.application.usecase;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.application.mapper.DeleteCommentDataMapper;
import com.process.sh4re.domain.code.domain.Code;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteCommentUseCase {

    private final DeleteCommentDataMapper deleteCommentDataMapper;

    public DeleteCommentData.DeleteCommentResult deleteComment(DeleteCommentData.DeleteCommentCommand command) {
        // logic
        Code deletedCode = new Code();
        return deleteCommentDataMapper.toResult(deletedCode);
    }
}
