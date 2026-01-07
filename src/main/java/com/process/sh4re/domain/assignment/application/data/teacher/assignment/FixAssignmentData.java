package com.process.sh4re.domain.assignment.application.data.teacher.assignment;

import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.time.LocalDateTime;

public class FixAssignmentData {
    @Builder
    public record Command(
            Long subjectId,
            String title,
            String description,
            String inputDescription,
            String outputDescription,
            AttachedFilesVo.Vo attachedFiles,
            TestCasesVo.Vo testCases,
            LocalDateTime deadline,
            Long unitId,
            Actor actor,
            Long assignmentId
    ) {
    }

    @Builder
    public record Result(
            Long id,
            Long subjectId,
            String title,
            String description,
            String inputDescription,
            String outputDescription,
            AttachedFilesVo.Vo attachedFiles,
            TestCasesVo.Vo testCases,
            LocalDateTime deadline,
            Long unitId
    ) {
    }
}
