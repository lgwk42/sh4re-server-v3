package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.vo.StudentVo;
import lombok.Builder;

import java.util.List;

public class AddClassToSubjectData {
    @Builder
    public record Command(
            Actor actor,
            Integer year,
            Integer grade,
            Integer classNumber
    ) {
    }

    @Builder
    public record Result(
            Long subjectId,
            Integer addedCount,
            List<StudentVo> addedStudentIds,
            Integer duplicatedCount,
            List<StudentVo> duplicatedStudentIds
    ) {
    }
}
