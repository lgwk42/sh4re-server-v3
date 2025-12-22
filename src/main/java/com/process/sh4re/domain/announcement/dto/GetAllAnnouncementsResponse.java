package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

public record GetAllAnnouncementsResponse(
        @NotNull(message = "공지사항 리스트는 필수 반환값입니다.")
        List<AnnouncementDto> announcements
) {
    public static GetAllAnnouncementsResponse from(List<Announcement> announcements) {
        return new GetAllAnnouncementsResponse(announcements.stream().map(AnnouncementDto::from).toList());
    }
}

@Builder
record AnnouncementDto(
        @NotNull(message = "아이디는 비워두어선 안됩니다.")
        Long id,
        @NotNull(message = "레이블은 비워두어선 안됩니다.")
        String label,
        @NotNull(message = "제목은 비워두어선 안됩니다.")
        String title,
        @NotNull(message = "저자는 비워두어선 안됩니다.")
        String author,
        @NotNull(message = "내용은 비워두어선 안됩니다.")
        String content,
        @NotNull(message = "생성일자는 비워두어선 안됩니다.")
        String createdAt
) {
    public static AnnouncementDto from(Announcement announcement) {
        return AnnouncementDto.builder()
                .id(announcement.getId())
                .label(announcement.getLabel())
                .title(announcement.getTitle())
                .author(announcement.getAuthor())
                .content(announcement.getContent())
                .createdAt(announcement.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .build();
    }
}
