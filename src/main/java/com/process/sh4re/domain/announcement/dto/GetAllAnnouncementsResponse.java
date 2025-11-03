package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.process.sh4re.domain.announcement.domain.Announcement;

public record GetAllAnnouncementsResponse(
        List<AnnouncementDto> announcements
) {
    public static GetAllAnnouncementsResponse from(List<Announcement> announcements) {
        return new GetAllAnnouncementsResponse(announcements.stream().map(AnnouncementDto::from).toList());
    }
}

record AnnouncementDto(
        Long id,
        String label,
        String title,
        String author,
        String content,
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
