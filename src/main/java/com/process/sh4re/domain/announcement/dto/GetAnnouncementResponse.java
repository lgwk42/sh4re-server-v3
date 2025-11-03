package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;

import com.process.sh4re.domain.announcement.domain.Announcement;

public record GetAnnouncementResponse(
        Long id,
        String label,
        String title,
        String author,
        String content,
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