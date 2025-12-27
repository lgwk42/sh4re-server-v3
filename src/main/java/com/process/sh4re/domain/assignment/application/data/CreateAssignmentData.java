package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.TestCases;
import lombok.Builder;

import java.util.Date;
import java.util.List;

public class CreateAssignmentData {
    @Builder
    public record Command(
            Long subjectId,
            String title,
            String description,
            List<AttachedFiles> attachedFiles,
            TestCases testCases,
            Date deadline,
            Long unitId
    ) {
    }

    @Builder
    public record Result(
            Long id,
            Long subjectId,
            String title,
            String description,
            List<AttachedFiles> attachedFiles,
            TestCases testCases,
            Date deadline,
            Long unitId
    ) {
    }
}
