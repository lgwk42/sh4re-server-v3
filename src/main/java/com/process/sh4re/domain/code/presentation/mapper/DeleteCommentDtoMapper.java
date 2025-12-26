package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.DeleteCommentData;
import com.process.sh4re.domain.code.presentation.dto.DeleteCommentDto;
import org.springframework.stereotype.Component;

@Component
public class DeleteCommentDtoMapper {

    public DeleteCommentDto.Response toResponse(DeleteCommentData.DeleteCommentResult result) {
        return DeleteCommentDto.Response.builder()
                .id(result.id())
                .build();
    }
}
