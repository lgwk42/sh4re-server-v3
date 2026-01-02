package com.process.sh4re.domain.code.presentation.mapper;

import com.process.sh4re.domain.code.application.data.UpdateCommentData;
import com.process.sh4re.domain.code.presentation.dto.UpdateCommentDto;
import org.springframework.stereotype.Component;

@Component
public class UpdateCommentDtoMapper {
    public UpdateCommentDto.Response toResponse(UpdateCommentData.Result result) {
        return UpdateCommentDto.Response.builder()
                .id(result.id())
                .content(result.content())
                .build();
    }
}
