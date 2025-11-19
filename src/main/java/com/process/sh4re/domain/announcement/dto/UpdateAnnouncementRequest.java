package com.process.sh4re.domain.announcement.dto;

import jakarta.validation.constraints.NotBlank;
import com.process.sh4re.domain.announcement.domain.Announcement;

public record UpdateAnnouncementRequest(
        @NotBlank(message = "작성자는 필수 입력값 입니다.")
        String announcementAuthor,
        @NotBlank(message = "내용은 필수 입력값 입니다.")
        String announcementContent
) {
    public Announcement toEntity(Announcement existing) {
        existing.setAnnouncementContent(this.announcementContent);
        return existing;
    }
}