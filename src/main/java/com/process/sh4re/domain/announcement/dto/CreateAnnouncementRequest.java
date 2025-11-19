package com.process.sh4re.domain.announcement.dto;

import com.process.sh4re.domain.auth.domain.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import com.process.sh4re.domain.announcement.domain.Announcement;

public record CreateAnnouncementRequest(
        @NotBlank(message = "제목은 필수 입력값 입니다.")
        @Length(min = 3, message = "제목은 3자 이상이여야 합니다.")
        String announcementTitle,

        @NotBlank(message = "작성자는 필수 입력값 입니다.")
        String announcementAuthor,

        @NotBlank(message = "내용은 필수 입력값 입니다.")
        String announcementContent,

        @Valid
        @NotNull(message = "대상은 필수 입력값 입니다.")
        TargetDto target
) {
    public Announcement toEntity(User author) {
        return Announcement.builder()
                .announcementTitle(this.announcementTitle)
                .announcementAuthor(author)
                .announcementContent(this.announcementContent)
                .announcementGrade(this.target.grade())
                .announcementSchoolYear(this.target.year())
                .announcementClassNumber(this.target.classNumber())
                .build();
    }
}