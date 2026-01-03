package com.process.sh4re.domain.assignment.application.data.legacy;

import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import lombok.Builder;

import java.util.Date;
import java.util.List;

public class CreateAssignmentData {
    @Builder
    public record Command(
            Long subjectId,
            String title,
            String description,
            List<AttachedFilesVo> attachedFiles,
            TestCasesVo testCases,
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
            List<AttachedFilesVo> attachedFiles,
            TestCasesVo testCases,
            Date deadline,
            Long unitId
    ) {
    }
}
