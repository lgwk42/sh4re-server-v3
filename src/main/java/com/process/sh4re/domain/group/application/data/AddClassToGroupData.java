package com.process.sh4re.domain.group.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.vo.StudentVo;

import java.util.List;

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
