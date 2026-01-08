package com.process.sh4re.domain.group.presentation.dto;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.AddClassToGroupData;
import com.process.sh4re.domain.subject.vo.StudentVo;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class AddClassToGroupDto {
    public record Request(
            @NotNull Integer year,
            @NotNull Integer grade,
            @NotNull Integer classNumber
    ) {
        public AddClassToGroupData.Command toCommand(Actor actor) {
            return new AddClassToGroupData.Command(actor, year, grade, classNumber);
        }
    }

    public record Response(
            List<StudentVo> addedStudents,
            List<StudentVo> duplicatedStudents
    ) {
        public static Response from(AddClassToGroupData.Result result) {
            return new Response(result.addedStudents(), result.duplicatedStudents());
        }
    }
}
