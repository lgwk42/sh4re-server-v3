package com.process.sh4re.domain.assignment.application.data.dashboard;

import com.process.sh4re.domain.assignment.vo.legacy.ClassVo;
import com.process.sh4re.domain.assignment.vo.legacy.ClassesVo;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import java.util.List;
import lombok.Builder;

public class FindDashboardClassesData {

    @Builder
    public record Command(
            Long subjectId,
            Actor actor
    ) {}

    @Builder
    public record Result(
            List<ClassVo> classes
    ) {
        public static Result from(ClassesVo vo) {
            return new Result(vo.classes());
        }
    }
}
