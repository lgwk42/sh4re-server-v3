package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.PresignAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.PresignAssignmentDto;

public class PresignAssignmentDtoMapper {
    public static PresignAssignmentDto.Response toResponse(PresignAssignmentData.Result result) {
        return PresignAssignmentDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .fileUrl(result.fileUrl())
                .build();
    }
}
