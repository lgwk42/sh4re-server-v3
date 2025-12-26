package com.process.sh4re.domain.handout.presentation.mapper;

import com.process.sh4re.domain.handout.application.data.GetHandoutFileAccessData;
import com.process.sh4re.domain.handout.presentation.dto.GetHandoutFileAccessDto;
import org.springframework.stereotype.Component;

@Component
public class GetHandoutFileAccessDtoMapper {

    public GetHandoutFileAccessDto.Response toResponse(GetHandoutFileAccessData.Result result) {
        return GetHandoutFileAccessDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .filename(result.filename())
                .contentType(result.contentType())
                .size(result.size())
                .downloadUrl(result.downloadUrl())
                .build();
    }
}
