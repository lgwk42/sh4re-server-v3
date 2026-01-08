package com.process.sh4re.domain.group.presentation.dto;

import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.AddClassToGroupData;
import com.process.sh4re.domain.subject.vo.StudentVo;

import jakarta.validation.constraints.NotNull;

public class AddClassToGroupDto {
    public record Request(
            @NotNull(message = "연도는 필수입니다.") Integer year,
            @NotNull(message = "학년은 필수입니다.") Integer grade,
            @NotNull(message = "반은 필수입니다.") Integer classNumber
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
