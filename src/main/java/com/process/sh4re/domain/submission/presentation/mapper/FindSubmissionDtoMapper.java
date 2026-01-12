package com.process.sh4re.domain.submission.presentation.mapper;

import com.process.sh4re.domain.submission.application.data.FindSubmissionData;
import com.process.sh4re.domain.submission.presentation.dto.FindSubmissionDto;
import org.springframework.stereotype.Component;

@Component
public class FindSubmissionDtoMapper {
    public static FindSubmissionDto.Response toResponse(FindSubmissionData.Result result) {
        return FindSubmissionDto.Response.builder()
                .mySubmission(result.mySubmission())
                .build();
    }
}
