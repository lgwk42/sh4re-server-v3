package com.process.sh4re.domain.announcement.dto;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAnnouncementResponse(
        @NotNull(message = "아이디는 필수 반환값입니다.")
        Long id,
        @NotBlank(message = "제목을 비워서 반환할 수 없습니다.")
        String title,
        @NotBlank(message = "내용을 비워서 반환할 수 없습니다.")
        String content
) {
    public static GetAnnouncementResponse from(Announcement announcement) {
        return GetAnnouncementResponse.builder()
                .id(announcement.getId())
                .title(announcement.getTitle())
                .content(announcement.getContent())
                .build();
    }
}