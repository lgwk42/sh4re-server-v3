package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import lombok.Builder;

public class GetCurrentStudentInfoData {

    @Builder
    public record Command(
        Actor actor
    ) {}

    @Builder
    public record Result(
        Long userId,
        StudentInfo studentInfo
    ) {}
}
