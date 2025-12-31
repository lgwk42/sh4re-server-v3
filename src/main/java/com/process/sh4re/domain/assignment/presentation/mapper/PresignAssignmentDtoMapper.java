package com.process.sh4re.domain.assignment.presentation.mapper;

import com.process.sh4re.domain.assignment.application.data.PresignAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.PresignAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class PresignAssignmentDtoMapper {
    public static PresignAssignmentDto.Response toResponse(PresignAssignmentData.Result result) {
        return PresignAssignmentDto.Response.builder()
                .uploadUrl(result.uploadUrl())
                .build();
    }
}
