package com.process.sh4re.domain.user.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

public class RegisterStudentData {

    @Builder
    public record Command(
        String username,
        String email,
        String name,
        Integer grade,
        Integer classNumber,
        Integer studentNumber,
        Actor actor
    ) {}

    @Builder
    public record Result(
        Long userId
    ) {}
}
