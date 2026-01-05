package com.process.sh4re.domain.assignment.presentation.mapper.all;

import com.process.sh4re.domain.assignment.application.data.all.PresignAssignmentData;
import com.process.sh4re.domain.assignment.presentation.dto.all.PresignAssignmentDto;
import org.springframework.stereotype.Component;

@Component
public class PresignAssignmentDtoMapper {
    public static PresignAssignmentDto.Response toResponse(PresignAssignmentData.Result result) {
        return PresignAssignmentDto.Response.builder()
                .uploadUrl(result.uploadUrl())
                .build();
    }
}
