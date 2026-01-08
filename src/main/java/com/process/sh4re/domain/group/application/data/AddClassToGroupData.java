package com.process.sh4re.domain.group.application.data;

import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.vo.StudentVo;

public class AddClassToGroupData {
    public record Command(
            Actor actor,
            Integer year,
            Integer grade,
            Integer classNumber
    ) {}

    public record Result(
            List<StudentVo> addedStudents,
            List<StudentVo> duplicatedStudents
    ) {}
}
