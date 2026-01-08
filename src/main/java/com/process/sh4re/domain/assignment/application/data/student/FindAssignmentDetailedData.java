package com.process.sh4re.domain.assignment.application.data.student;

import com.process.sh4re.domain.assignment.domain.enums.GroupAssignmentStatus;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import com.process.sh4re.domain.assignment.vo.TestCasesVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.submission.vo.MySubmissionVo;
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
            TestCasesVo testCases,
            MySubmissionVo mySubmission,
            LocalDateTime deadline,
            GroupAssignmentStatus status,
            String authorName,
            AttachedFilesVo attachedFiles
    ) {
    }
}
