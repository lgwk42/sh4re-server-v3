package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotNull;

public record GetAllAnnouncementsResponse(
        @NotNull(message = "Null을 반환할 수 없습니다.")
        List<AnnouncementDto> announcements
) {
    public static GetAllAnnouncementsResponse from(List<Announcement> announcements) {
        return new GetAllAnnouncementsResponse(announcements.stream().map(AnnouncementDto::from).toList());
    }
}

record AnnouncementDto(
        @NotNull(message = "Null을 반환할 수 없습니다.")
        Long id,
        @NotNull(message = "공백을 반환할 수 없습니다.")
        String label,
        @NotNull(message = "공백을 반환할 수 없습니다.")
        String title,
        @NotNull(message = "공백을 반환할 수 없습니다.")
        String author,
        @NotNull(message = "공백을 반환할 수 없습니다.")
        String content,
        @NotNull(message = "공백을 반환할 수 없습니다.")
        String createdAt
) {
    public static AnnouncementDto from(Announcement announcement) {
        return new AnnouncementDto(
                announcement.getId(),
                announcement.getLabel(),
                announcement.getTitle(),
                announcement.getAuthor(),
                announcement.getContent(),
                announcement.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
}
