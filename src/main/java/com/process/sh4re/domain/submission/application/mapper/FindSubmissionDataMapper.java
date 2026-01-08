package com.process.sh4re.domain.submission.application.mapper;

import com.process.sh4re.domain.submission.application.data.FindSubmissionData;
import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.presentation.mapper.vo.MySubmissionVoMapper;
import org.springframework.stereotype.Component;

@Component
public class FindSubmissionDataMapper {
    public static FindSubmissionData.Result toResult(Submission submission) {
        return FindSubmissionData.Result.builder()
                .mySubmission(MySubmissionVoMapper.toVo(submission))
                .build();
    }
}
