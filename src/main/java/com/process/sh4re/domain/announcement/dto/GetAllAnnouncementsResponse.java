package com.process.sh4re.domain.announcement.dto;

import java.util.List;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record GetAllAnnouncementsResponse(
        @NotNull(message = "공지사항 리스트는 필수 반환값입니다.")
        List<GetAnnouncementResponse> announcements
) {
    public static GetAllAnnouncementsResponse from(List<Announcement> announcements) {
        return GetAllAnnouncementsResponse.builder()
                .announcements(announcements.stream().map(GetAnnouncementResponse::from).toList())
                .build();
    }
}
