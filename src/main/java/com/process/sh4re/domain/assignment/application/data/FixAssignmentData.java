package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFiles;
import com.process.sh4re.domain.assignment.presentation.vo.TestCases;
import lombok.Builder;

import java.util.List;

public class FixAssignmentData {
    @Builder
    public record Command(
            String title,
            String description,
            Long unitId,
            List<AttachedFiles> attachedFiles,
            TestCases testCases
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title,
            String description,
            Long unitId,
            List<AttachedFiles> attachedFiles,
            TestCases testCases
    ) {
    }
}
