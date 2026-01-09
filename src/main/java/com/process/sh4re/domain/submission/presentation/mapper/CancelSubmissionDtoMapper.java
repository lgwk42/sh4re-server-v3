package com.process.sh4re.domain.submission.presentation.mapper;

import com.process.sh4re.domain.submission.application.data.CancelSubmissionData;
import com.process.sh4re.domain.submission.presentation.dto.CancelSubmissionDto;
import org.springframework.stereotype.Component;

@Component
public class CancelSubmissionDtoMapper {
    public static CancelSubmissionDto.Response toResponse(CancelSubmissionData.Result result) {
        return CancelSubmissionDto.Response.builder()
                .id(result.id())
                .build();
    }
}
