package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindAttachedFileData;
import com.process.sh4re.domain.assignment.presentation.dto.FindAttachedFileDto;

public class FindAttachedFileDtoMapper {
    public static FindAttachedFileDto.Response toResponse(FindAttachedFileData.Result result) {
        return FindAttachedFileDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .url(result.url())
                .build();
    }
}
