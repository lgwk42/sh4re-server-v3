package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GetAnnouncementResponse(
        @NotNull(message = "Null을 반환할 수 없습니다.")
        Long id,
        @NotBlank(message = "공백을 반환할 수 없습니다.")
        String label,
        @NotBlank(message = "공백을 반환할 수 없습니다.")
        String title,
        @NotBlank(message = "공백을 반환할 수 없습니다.")
        String author,
        @NotBlank(message = "공백을 반환할 수 없습니다.")
        String content,
        @NotBlank(message = "공백을 반환할 수 없습니다.")
        String createdAt
) {
    public static GetAnnouncementResponse from(Announcement announcement) {
        return new GetAnnouncementResponse(
                announcement.getId(),
                announcement.getLabel(),
                announcement.getTitle(),
                announcement.getAuthor(),
                announcement.getContent(),
                announcement.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
}