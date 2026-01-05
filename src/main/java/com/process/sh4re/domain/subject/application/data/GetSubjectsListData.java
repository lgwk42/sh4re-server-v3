package com.process.sh4re.domain.subject.application.data;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import lombok.Builder;

import java.util.List;

public class GetSubjectsListData {
    @Builder
    public record Command(
            Actor actor,
            Integer year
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
            Integer year,
            Integer grade,
            String createdAt,
            TeacherResult teacher,
            List<StudentResult> students
    ) {
    }

    @Builder
    public record TeacherResult(
            Long id,
            String name,
            String profileUrl
    ) {
    }

    @Builder
    public record StudentResult(
            Long id,
            String name,
            String profileUrl
    ) {
    }
}
