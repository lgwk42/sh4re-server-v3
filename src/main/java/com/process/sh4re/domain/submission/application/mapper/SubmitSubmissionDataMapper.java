package com.process.sh4re.domain.submission.application.mapper;

import com.process.sh4re.domain.submission.application.data.SubmitSubmissionData;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import org.springframework.stereotype.Component;

@Component
public class SubmitSubmissionDataMapper {
    public static SubmitSubmissionData.Result toResult(Submission submission) {
        return SubmitSubmissionData.Result.builder()
                .id(submission.getGroupAssignment().getId())
                .build();
    }
}
