package com.process.sh4re.domain.assignment.application.data.student.find;

import com.process.sh4re.domain.assignment.domain.enums.AssignmentStatus;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.MySubmissionVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.time.LocalDateTime;

public class FindAssignmentDetailedData {
    @Builder
    public record Command(
            Actor actor,
            Long id
    ) {
    }

    @Builder
    public record Result(
            Long id,
            Long subjectId,
            Long unitId,
            String title,
            String description,
            TestCasesVo.Vo testCases,
            MySubmissionVo mySubmission,
            LocalDateTime deadline,
            AssignmentStatus status,
            String authorName,
            AttachedFilesVo.Vo attachedFiles
    ) {
    }
}
