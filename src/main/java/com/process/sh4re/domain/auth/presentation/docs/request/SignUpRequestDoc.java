package com.process.sh4re.domain.auth.presentation.docs.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "회원가입 요청", example = """
    {
        "username": "student01",
        "password": "P@ssw0rd!",
        "email": "student01@example.com",
        "name": "김철수",
        "grade": 2,
        "class_number": 1,
        "student_number": 12
    }
""")
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDoc {
    @Schema(description = "아이디")
    private String username;

    @Schema(description = "비밀번호")
    private String password;

    @Schema(description = "이메일")
    private String email;

    @Schema(description = "이름")
    private String name;

    @Schema(description = "학년")
    private Integer grade;

    @Schema(description = "반")
    private Integer class_number;

    @Schema(description = "번호")
    private Integer student_number;
}
