package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.domain.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class DeleteCommentDataMapper {
    public DeleteCommentData.Result toResult(Comment comment) {
        return DeleteCommentData.Result.builder()
                .id(comment.getId())
                .build();
    }
}
