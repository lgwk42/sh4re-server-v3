package com.process.sh4re.domain.assignment.application.data;

import com.process.sh4re.domain.assignment.presentation.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.presentation.vo.TestCasesVo;
import lombok.Builder;

import java.util.List;

public class FixAssignmentData {
    @Builder
    public record Command(
            String title,
            String description,
            Long unitId,
            List<AttachedFilesVo> attachedFiles,
            TestCasesVo testCases
    ) {
    }

    @Builder
    public record Result(
            Long id,
            String title,
            String description,
            Long unitId,
            List<AttachedFilesVo> attachedFiles,
            TestCasesVo testCases
    ) {
    }
}
