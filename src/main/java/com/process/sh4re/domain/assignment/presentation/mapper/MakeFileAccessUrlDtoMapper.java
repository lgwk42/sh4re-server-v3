package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.MakeFileAccessUrlData;
import com.process.sh4re.domain.assignment.presentation.dto.MakeFileAccessUrlDto;
import org.springframework.stereotype.Component;

@Component
public class MakeFileAccessUrlDtoMapper {
    public static MakeFileAccessUrlDto.Response toResponse(MakeFileAccessUrlData.Result result) {
        return MakeFileAccessUrlDto.Response.builder()
                .url(result.url())
                .build();
    }
}
