package com.process.sh4re.domain.auth.presentation.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.process.sh4re.domain.auth.application.data.SignUpData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SignUpDto {
    public record Request(
        @NotBlank(message = "유저 아이디는 필수 입력값입니다.")
        String username,
        @NotBlank(message = "비밀번호는 필수 입력값입니다.")
        String password,
        @NotBlank(message = "이메일은 필수 입력값입니다.")
        String email,
        @NotBlank(message = "이름은 필수 입력값입니다.")
        String name,
        @NotNull(message = "학년은 필수 입력값입니다.")
        Integer grade,
        @JsonProperty("class_number")
        @NotNull(message = "반 번호는 필수 입력값입니다.")
        Integer classNumber,
        @JsonProperty("student_number")
        @NotNull(message = "학번은 필수 입력값입니다.")
        Integer studentNumber,
        @JsonProperty("tenent_id")
        @NotNull(message = "테넌트 아이디는 필수 입력값입니다.")
        String tenantId
    ) {
        public SignUpData.Command toCommand(String tenantId) {
            return SignUpData.Command.builder()
                    .username(username)
                    .password(password)
                    .email(email)
                    .name(name)
                    .grade(grade)
                    .classNumber(classNumber)
                    .studentNumber(studentNumber)
                    .tenantId(tenantId)
                    .build();
        }
    }
}