package com.process.sh4re.domain.announcement.dto;

import com.process.sh4re.domain.announcement.domain.Announcement;
import com.process.sh4re.global.annotation.ValidEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

@Builder
public record UpdateAnnouncementResponse(
        @NotBlank(message = "라벨은 필수 입력값 입니다.")
        @ValidEnum(enumClass = CreateAnnouncementRequest.AnnouncementLabel.class, message = "라벨은 '공지' 또는 '과제'만 가능합니다.")
        String label,

        @NotBlank(message = "제목은 필수 입력값 입니다.")
        @Length(min = 3, message = "제목은 3자 이상이여야 합니다.")
        String title,

        @NotBlank(message = "작성자는 필수 입력값 입니다.")
        String author,

        @NotBlank(message = "내용은 필수 입력값 입니다.")
        String content,

        @Valid
        @NotNull(message = "대상은 필수 입력값 입니다.")
        Target target
) {
    public Announcement toEntity(Long authorId) {
        return Announcement
                .builder()
                .label(this.label())
                .title(this.title)
                .author(this.author)
                .content(this.content)
                .grade(this.target.grade())
                .schoolYear(this.target.year())
                .classNumber(this.target.classNumber())
                .authorId(authorId)
                .build();
    }

    public enum AnnouncementLabel {
        ANNOUNCEMENT, ASSIGNMENT
    }
}
