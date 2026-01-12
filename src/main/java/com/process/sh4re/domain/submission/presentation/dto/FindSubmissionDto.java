package com.process.sh4re.domain.submission.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.submission.vo.MySubmissionVo;
import lombok.Builder;

public class FindSubmissionDto {
    @Builder
    public record Response(
        @JsonProperty("my_submission")
        MySubmissionVo mySubmission
    ) {}
}
