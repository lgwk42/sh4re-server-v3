package com.process.sh4re.domain.group.presentation.dto;

import java.util.List;

import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.group.application.data.AddStudentsToGroupData;
import com.process.sh4re.domain.subject.vo.StudentVo;

import jakarta.validation.constraints.NotEmpty;

public class AddStudentsToGroupDto {
    public record Request(
            @NotEmpty(message = "학생 ID 목록은 필수입니다.")
            List<Long> studentIds
    ) {
        public AddStudentsToGroupData.Command toCommand(Actor actor) {
            return new AddStudentsToGroupData.Command(actor, studentIds);
        }
    }

    public record Response(
            List<StudentVo> addedStudents,
            List<StudentVo> duplicatedStudents,
            List<Long> notFoundStudentIds
    ) {
        public static Response from(AddStudentsToGroupData.Result result) {
            return new Response(result.addedStudents(), result.duplicatedStudents(), result.notFoundStudentIds());
        }
    }
}
