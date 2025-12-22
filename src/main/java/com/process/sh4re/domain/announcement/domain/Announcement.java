package com.process.sh4re.domain.announcement.domain;

import com.process.sh4re.global.domain.Base;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Announcement extends Base {
    @NotBlank
    private String label;

    @NotBlank
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    private String content;

    @NotNull
    private Integer schoolYear;

    @NotNull
    private Integer grade;

    @NotNull
    private Integer classNumber;

    @NotNull
    private Long authorId;
}