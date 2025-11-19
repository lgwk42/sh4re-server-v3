package com.process.sh4re.domain.announcement.controller;

import com.process.sh4re.domain.announcement.domain.Announcement;
import com.process.sh4re.domain.announcement.usecase.AnnouncementUseCase;
import com.process.sh4re.domain.announcement.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import com.process.sh4re.global.dto.ApiResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/announcements")
@RequiredArgsConstructor
public class AnnouncementController {
    private final AnnouncementUseCase announcementUseCase;

    @GetMapping
    public ResponseEntity<ApiResponse<GetAllAnnouncementsResponse>> getAllAnnouncements() {
        List<Announcement> response = announcementUseCase.getAllAnnouncements();
        return ResponseEntity.ok(ApiResponse.success(GetAllAnnouncementsResponse.from(response)));
    }

    @GetMapping("/{announcementId}")
    public ResponseEntity<ApiResponse<GetAnnouncementResponse>> getAnnouncement(
            @PathVariable Long announcementId
    ) {
        Announcement response = announcementUseCase.getAnnouncement(announcementId);
        return ResponseEntity.ok(ApiResponse.success(GetAnnouncementResponse.from(response)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Long>> createAnnouncement(
            @Valid @RequestBody CreateAnnouncementRequest request
    ) {
        Long response = announcementUseCase.createAnnouncement(request);
        return ResponseEntity.created(URI.create("/api/v1/announcements/" + response))
                .body(ApiResponse.success(
                        response,
                        "공지사항이 추가되었습니다."
                ));
    }

    @PatchMapping("/{announcementId}")
    public ResponseEntity<ApiResponse<UpdateAnnouncementResponse>> updateAnnouncement(
            @PathVariable Long announcementId,
            @Valid @RequestBody UpdateAnnouncementRequest request
    ) {
        Map<String, String> response = announcementUseCase.updateAnnouncement(announcementId, request);
        return ResponseEntity.ok(ApiResponse.success(
                UpdateAnnouncementResponse.from(response),
                "공지가 수정되었습니다."
        ));
    }

    @DeleteMapping("/{announcementId}")
    public ResponseEntity<ApiResponse<String>> deleteAnnouncement(@PathVariable Long announcementId) {
        announcementUseCase.deleteAnnouncement(announcementId);
        return ResponseEntity.ok(ApiResponse.success("공지가 삭제되었습니다."));
    }
}