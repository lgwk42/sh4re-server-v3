package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.AddStudentsToSubjectData;
import com.process.sh4re.domain.subject.vo.StudentVo;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

import java.util.List;

public class AddStudentsToSubjectDto {
    public record Request(
            @NotEmpty(message = "학생 ID 목록은 비어있을 수 없습니다.")
            @JsonProperty("student_ids")
            List<Long> studentIds
    ) {
        public AddStudentsToSubjectData.Command toCommand(Actor actor) {
            return AddStudentsToSubjectData.Command.builder()
                    .actor(actor)
                    .studentIds(studentIds)
                    .build();
        }
    }

    @Builder
    public record Response(
            @JsonProperty("subject_id")
            Long subjectId,
            @JsonProperty("added_count")
            Integer addedCount,
            @JsonProperty("added_student_ids")
            List<StudentVo> addedStudentIds,
            @JsonProperty("duplicated_count")
            Integer duplicatedCount,
            @JsonProperty("duplicated_student_ids")
            List<StudentVo> duplicatedStudentIds
    ) {
    }
}
