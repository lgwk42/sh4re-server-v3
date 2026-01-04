package com.process.sh4re.domain.assignment.presentation.mapper.legacy;

import com.process.sh4re.domain.assignment.application.data.legacy.PresignAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.legacy.PresignAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class PresignAssignmentDtoMapper {
    public static PresignAssignmentDto.Response toResponse(PresignAssignmentData.Result result) {
        return PresignAssignmentDto.Response.builder()
                .uploadUrl(result.uploadUrl())
                .build();
    }
}
