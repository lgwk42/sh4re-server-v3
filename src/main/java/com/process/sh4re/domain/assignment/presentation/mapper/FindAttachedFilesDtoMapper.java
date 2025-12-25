package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.FindAttachedFilesData;
import com.process.sh4re.domain.assignment.presentation.dto.FindAttachedFilesDto;

public class FindAttachedFilesDtoMapper {
    public static FindAttachedFilesDto.Response toResponse(FindAttachedFilesData.Result result) {
        return FindAttachedFilesDto.Response.builder()
                .attachedFiles(
                        result.attachedFiles().stream()
                                .map(FindAttachedFileDtoMapper::toResponse)
                                .toList()
                )
                .build();
    }
}
