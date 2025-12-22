package com.process.sh4re.domain.announcement.dto;

import java.time.format.DateTimeFormatter;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAnnouncementResponse(
        @NotNull(message = "아이디는 필수 반환값입니다.")
        Long id,
        @NotBlank(message = "레이블을 비워서 반환할 수 없습니다.")
        String label,
        @NotBlank(message = "제목을 비워서 반환할 수 없습니다.")
        String title,
        @NotBlank(message = "저자를 비워서 반환할 수 없습니다.")
        String author,
        @NotBlank(message = "내용을 비워서 반환할 수 없습니다.")
        String content,
        @NotBlank(message = "생성일자를 비워서 반환할 수 없습니다.")
        String createdAt
) {
    public static GetAnnouncementResponse from(Announcement announcement) {
        return GetAnnouncementResponse.builder()
                .id(announcement.getId())
                .label(announcement.getLabel())
                .title(announcement.getTitle())
                .author(announcement.getAuthor())
                .content(announcement.getContent())
                .createdAt(announcement.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .build();
    }
}