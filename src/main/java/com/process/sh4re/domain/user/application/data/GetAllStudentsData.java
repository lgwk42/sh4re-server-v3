package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.presentation.vo.ManagedStudentVo;
import java.util.List;
import lombok.Builder;

public class GetAllStudentsData {

    @Builder
    public record Command(
        Actor actor
    ) {}

    @Builder
    public record Result (
        List<ManagedStudentVo> students
    ) {}
}
