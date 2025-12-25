package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.UploadAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.UploadAssignmentDto;

public class UploadAssignmentDtoMapper {
    public static UploadAssignmentDto.Response toResponse(UploadAssignmentData.Result result) {
        return UploadAssignmentDto.Response.builder()
                .id(result.id())
                .title(result.title())
                .fileUrl(result.fileUrl())
                .build();
    }
}
