package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.domain.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CreateCommentDataMapper {
    public CreateCommentData.Result toResult(Comment comment) {
        return CreateCommentData.Result.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .build();
    }
}
