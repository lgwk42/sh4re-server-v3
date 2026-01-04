package com.process.sh4re.domain.assignment.application.data.legacy;

import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.CodePileVo;
import lombok.Builder;

public class FindStudentAssignmentData {
    @Builder
    public record Result(
            CodePileVo codePile,
            AttachedFilesVo attachedFiles
    ) {
    }
}
