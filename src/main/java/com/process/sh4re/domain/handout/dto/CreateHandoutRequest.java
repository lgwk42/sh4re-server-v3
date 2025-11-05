package com.process.sh4re.domain.handout.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.unit.domain.Unit;

public record CreateHandoutRequest(
        @NotBlank(message = "제목은 필수 입력값 입니다.")
        @Length(min = 3, message = "제목은 3자 이상이여야 합니다.")
        String title,

        @NotBlank(message = "설명은 필수 입력값 입니다.")
        String description,

        @NotBlank(message = "파일 URL은 필수 입력값 입니다.")
        String fileUrl,

        @NotNull(message = "과목 ID는 필수 입력값 입니다.")
        Long subjectId,

        @NotNull(message = "단원 ID는 필수 입력값 입니다.")
        Long unitId
) {
    public Handout toEntity(Long authorId, Subject subject, Unit unit) {
        return Handout
                .builder()
                .title(this.title)
                .description(this.description)
                .fileUrl(this.fileUrl)
                .subject(subject)
                .unit(unit)
                .authorId(authorId)
                .build();
    }
}