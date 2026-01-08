package com.process.sh4re.domain.submission.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.submission.vo.MySubmissionVo;
import lombok.Builder;

public class FindSubmissionData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {}

    @Builder
    public record Result(
            MySubmissionVo mySubmission
    ) {}
}
