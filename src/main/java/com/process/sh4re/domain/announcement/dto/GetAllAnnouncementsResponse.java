package com.process.sh4re.domain.announcement.dto;

import java.util.List;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAllAnnouncementsResponse(
        @NotNull(message = "공지사항 리스트는 필수 반환값입니다.")
        List<AnnouncementDto> announcements
) {
    public static GetAllAnnouncementsResponse from(List<Announcement> announcements) {
        return GetAllAnnouncementsResponse.builder()
                .announcements(announcements.stream().map(AnnouncementDto::from).toList())
                .build();
    }
}

@Builder
record AnnouncementDto(
        @NotNull(message = "아이디는 비워두어선 안됩니다.")
        Long id,
        @NotBlank(message = "제목은 비워두어선 안됩니다.")
        String title,
        @NotBlank(message = "내용은 비워두어선 안됩니다.")
        String content
) {
    public static AnnouncementDto from(Announcement announcement) {
        return AnnouncementDto.builder()
                .id(announcement.getId())
                .title(announcement.getTitle())
                .content(announcement.getContent())
                .build();
    }
}
