package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.vo.StudentVo;
import lombok.Builder;

import java.util.List;

public class AddStudentsToSubjectData {
    @Builder
    public record Command(
            Actor actor,
            List<Long> studentIds
    ) {
    }

    @Builder
    public record Result(
            Long subjectId,
            Integer addedCount,
            List<StudentVo> addedStudents,
            Integer duplicatedCount,
            List<StudentVo> duplicatedStudents
    ) {
    }
}
