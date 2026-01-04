package com.process.sh4re.domain.user.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.domain.actor.Actor;
import com.process.sh4re.domain.user.application.data.EditStudentData;
import com.process.sh4re.domain.user.application.data.RegisterStudentData;
import lombok.Builder;

public class EditStudentDto {

    @Builder
    public record Request(
        String username,
        String email,
        String name,
        Integer grade,
        @JsonProperty("class_number")
        Integer classNumber,
        @JsonProperty("student_number")
        Integer studentNumber,
        Actor actor
    ) {

        public EditStudentData.Command toCommand(Actor actor) {
            return EditStudentData.Command.builder()
                .username(username)
                .email(email)
                .name(name)
                .grade(grade)
                .classNumber(classNumber)
                .studentNumber(studentNumber)
                .actor(actor)
                .build();
        }
    }
}
