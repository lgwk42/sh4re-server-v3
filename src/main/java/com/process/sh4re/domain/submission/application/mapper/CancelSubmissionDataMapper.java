package com.process.sh4re.domain.submission.application.mapper;

import com.process.sh4re.domain.submission.application.data.CancelSubmissionData;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import org.springframework.stereotype.Component;

@Component
public class CancelSubmissionDataMapper {
    public static CancelSubmissionData.Result toResult(Submission submission) {
        return CancelSubmissionData.Result.builder()
                .id(submission.getId())
                .build();
    }
}
