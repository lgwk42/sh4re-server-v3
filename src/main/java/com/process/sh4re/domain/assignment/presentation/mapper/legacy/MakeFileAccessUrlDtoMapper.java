package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.MakeFileAccessUrlData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.MakeFileAccessUrlDto;
import org.springframework.stereotype.Component;

@Component
public class MakeFileAccessUrlDtoMapper {
    public static MakeFileAccessUrlDto.Response toResponse(MakeFileAccessUrlData.Result result) {
        return MakeFileAccessUrlDto.Response.builder()
                .url(result.url())
                .build();
    }
}
