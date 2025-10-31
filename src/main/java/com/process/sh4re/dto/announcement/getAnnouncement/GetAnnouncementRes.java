package com.process.sh4re.dto.announcement.getAnnouncement;

import java.time.format.DateTimeFormatter;
import com.process.sh4re.domain.announcement.domain.Announcement;

public record GetAnnouncementRes(
    Long id,
    String label,
    String title,
    String author,
    String content,
    String createdAt
) {
  public static GetAnnouncementRes from(Announcement announcement) {
    return new GetAnnouncementRes(
        announcement.getId(),
        announcement.getLabel(),
        announcement.getTitle(),
        announcement.getAuthor(),
        announcement.getContent(),
        announcement.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    );
  }
}