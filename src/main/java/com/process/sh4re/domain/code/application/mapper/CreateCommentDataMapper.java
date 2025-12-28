package com.process.sh4re.domain.code.application.mapper;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.domain.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CreateCommentDataMapper {
    public CreateCommentData.CreateCommentResult toResult(Comment comment) {
        return CreateCommentData.CreateCommentResult.builder()
                .id(comment.getCommentId())
                .content(comment.getCommentContent())
                .build();
    }
}
