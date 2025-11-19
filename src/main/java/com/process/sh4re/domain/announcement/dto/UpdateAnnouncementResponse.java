package com.process.sh4re.domain.announcement.dto;

import com.process.sh4re.domain.announcement.domain.Announcement;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import org.hibernate.validator.constraints.Length;

import java.util.Map;

@Builder
public record UpdateAnnouncementResponse(
        @NotBlank(message = "제목은 필수 입력값 입니다.")
        @Length(min = 3, message = "제목은 3자 이상이여야 합니다.")
        String announcementTitle,
        @NotBlank(message = "내용은 필수 입력값 입니다.")
        String announcementContent
) {
    public static UpdateAnnouncementResponse from(Map<String, String> request) {
        Map.Entry<String, String> entry = request.entrySet().iterator().next();
        String title = entry.getKey();
        String content = entry.getValue();

        return UpdateAnnouncementResponse
                .builder()
                .announcementTitle(title)
                .announcementContent(content)
                .build();
    }
}
