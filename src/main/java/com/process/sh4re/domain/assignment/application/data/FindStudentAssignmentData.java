package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.CodePileVo;
import lombok.Builder;

public class FindStudentAssignmentData {
    @Builder
    public record Result(
            CodePileVo codePile,
            AttachedFilesVo attachedFiles
    ) {
    }
}
