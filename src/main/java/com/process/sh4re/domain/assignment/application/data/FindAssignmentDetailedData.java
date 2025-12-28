package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.MySubmissionVo;
import com.process.sh4re.domain.assignment.presentation.vo.TestCasesVo;
import lombok.Builder;

import java.util.Date;

public class FindAssignmentDetailedData {
    @Builder
    public record Result(
            Long id,
            Long subjectId,
            Long unitId,
            String title,
            String description,
            AttachedFilesVo attachedFiles,
            TestCasesVo testCases,
            MySubmissionVo mySubmission,
            Date deadline,
            AssignmentStatus status
    ) {
    }
}
