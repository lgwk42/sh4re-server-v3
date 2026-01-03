package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCommentData;
import com.process.sh4re.domain.code.domain.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class UpdateCommentDataMapper {
    public UpdateCommentData.Result toResult(Comment comment) {
        return UpdateCommentData.Result.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .build();
    }
}
