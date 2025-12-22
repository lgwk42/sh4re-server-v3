package com.process.sh4re.domain.announcement.dto;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAnnouncementResponse(
        @NotNull(message = "아이디는 비워두어선 안됩니다.")
        Long announcementId,
        @NotBlank(message = "제목은 비워두어선 안됩니다.")
        String announcementTitle,
        @NotBlank(message = "내용은 비워두어선 안됩니다.")
        String announcementContent
) {
    public static GetAnnouncementResponse from(Announcement announcement) {
        return GetAnnouncementResponse.builder()
                .announcementId(announcement.getAnnouncementId())
                .announcementTitle(announcement.getAnnouncementTitle())
                .announcementContent(announcement.getAnnouncementContent())
                .build();
    }
}