package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.CreateCommentData;
import com.process.sh4re.domain.code.presentation.dto.CreateCommentDto;
import org.springframework.stereotype.Component;

@Component
public class CreateCommentDtoMapper {

    public CreateCommentDto.Response toResponse(CreateCommentData.CreateCommentResult result) {
        return CreateCommentDto.Response.builder()
                .id(result.id())
                .content(result.content())
                .build();
    }
}
