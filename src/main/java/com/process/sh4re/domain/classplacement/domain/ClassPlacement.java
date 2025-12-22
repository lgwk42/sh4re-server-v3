package com.process.sh4re.domain.classplacement.domain;

import com.process.sh4re.global.domain.Base;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ClassPlacement extends Base {
    @NotNull
    Long userId;

    @NotNull
    Integer schoolYear;

    @NotNull
    int grade;

    @NotNull
    int classNumber;

    @NotNull
    int studentNumber;

    public ClassPlacement(
            Long userId,
            int grade,
            int classNumber,
            int studentNumber
    ) {
        this.userId = userId;
        this.schoolYear = LocalDate.now().getYear();
        this.grade = grade;
        this.classNumber = classNumber;
        this.studentNumber = studentNumber;
    }
}
