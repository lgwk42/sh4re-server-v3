package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.util.List;

public class GetSubjectsListData {
    @Builder
    public record Command(
            Actor actor
    ) {
    }

    @Builder
    public record Result(
            List<SubjectResult> subjects
    ) {
    }

    @Builder
    public record SubjectResult(
            Long id,
            String name,
            String description,
            String createdAt,
            TeacherResult teacher
    ) {
    }

    @Builder
    public record TeacherResult(
            Long id,
            String name
    ) {
    }
}
