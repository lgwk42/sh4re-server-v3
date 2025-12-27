package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.MySubmission;
import com.process.sh4re.domain.assignment.presentation.vo.TestCases;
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
            AttachedFiles attachedFiles,
            TestCases testCases,
            MySubmission mySubmission,
            Date deadline,
            AssignmentStatus status
    ) {
    }
}
