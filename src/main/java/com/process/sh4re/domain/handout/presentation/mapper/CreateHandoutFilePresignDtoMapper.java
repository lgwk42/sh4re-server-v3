package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.CreateHandoutFilePresignData;
import com.process.sh4re.domain.handout.presentation.dto.CreateHandoutFilePresignDto;
import org.springframework.stereotype.Component;

@Component
public class CreateHandoutFilePresignDtoMapper {

    public CreateHandoutFilePresignDto.Response toResponse(CreateHandoutFilePresignData.Result result) {
        return CreateHandoutFilePresignDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .filename(result.filename())
                .contentType(result.contentType())
                .size(result.size())
                .uploadUrl(result.uploadUrl())
                .build();
    }
}
