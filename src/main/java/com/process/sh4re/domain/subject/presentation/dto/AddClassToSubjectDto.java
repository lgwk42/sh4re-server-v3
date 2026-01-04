package com.process.sh4re.domain.subject.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.subject.application.data.AddClassToSubjectData;
import com.process.sh4re.domain.subject.vo.StudentVo;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.List;

public class AddClassToSubjectDto {
    public record Request(
            @NotNull(message = "연도는 필수입니다.")
            Integer year,
            @NotNull(message = "학년은 필수입니다.")
            Integer grade,
            @NotNull(message = "반 번호는 필수입니다.")
            @JsonProperty("class_number")
            Integer classNumber
    ) {
        public AddClassToSubjectData.Command toCommand(Actor actor) {
            return AddClassToSubjectData.Command.builder()
                    .actor(actor)
                    .year(year)
                    .grade(grade)
                    .classNumber(classNumber)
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
