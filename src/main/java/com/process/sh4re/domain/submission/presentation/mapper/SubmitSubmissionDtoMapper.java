package com.process.sh4re.domain.submission.presentation.mapper;

import com.process.sh4re.domain.submission.application.data.SubmitSubmissionData;
import com.process.sh4re.domain.submission.presentation.dto.SubmitSubmissionDto;
import org.springframework.stereotype.Component;

@Component
public class SubmitSubmissionDtoMapper {
    public static SubmitSubmissionDto.Response toResponse(SubmitSubmissionData.Result result) {
        return SubmitSubmissionDto.Response.builder()
                .id(result.id())
                .build();
    }
}
