package com.process.sh4re.domain.submission.presentation.mapper.vo;

import com.process.sh4re.domain.submission.domain.entity.Submission;
import com.process.sh4re.domain.submission.vo.MySubmissionVo;
import org.springframework.stereotype.Component;

@Component
public class MySubmissionVoMapper {
    public static MySubmissionVo toVo(Submission submission) {
        return MySubmissionVo.builder()
                .codePieces(submission.getCodePieces())
                .codePileVo(submission.getCodePile())
                .attachedFiles(submission.getAttachedFiles())
                .build();
    }
}
