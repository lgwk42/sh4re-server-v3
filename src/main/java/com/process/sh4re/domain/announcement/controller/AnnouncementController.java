package com.process.sh4re.domain.announcement.controller;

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
import com.process.sh4re.domain.announcement.dto.CreateAnnouncementResponse;
import com.process.sh4re.domain.announcement.dto.CreateAnnouncementReq;
import com.process.sh4re.domain.announcement.dto.GetAllAnnouncementsResponse;
import com.process.sh4re.domain.announcement.dto.GetAnnouncementResponse;
import com.process.sh4re.domain.announcement.dto.UpdateAnnouncementReq;
import com.process.sh4re.domain.announcement.usecase.AnnouncementUseCase;


@RestController
@RequestMapping("/api/v1/announcements")
@RequiredArgsConstructor
public class AnnouncementController {
  private final AnnouncementUseCase announcementUseCase;

  @GetMapping
  public ResponseEntity<ApiResponse<GetAllAnnouncementsResponse>> getAllAnnouncements() {
    GetAllAnnouncementsResponse response = announcementUseCase.getAllAnnouncements();
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @GetMapping("/{announcementId}")
  public ResponseEntity<ApiResponse<GetAnnouncementResponse>> getAnnouncement(@PathVariable Long announcementId) {
    GetAnnouncementResponse response = announcementUseCase.getAnnouncement(announcementId);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  @PostMapping
  public ResponseEntity<ApiResponse<CreateAnnouncementResponse>> createAnnouncement(@Valid @RequestBody CreateAnnouncementReq req) {
    CreateAnnouncementResponse response = announcementUseCase.createAnnouncement(req);
    return ResponseEntity.created(URI.create("/api/v1/announcements/" + response.id()))
        .body(ApiResponse.success(response));
  }

  @PatchMapping("/{announcementId}")
  public ResponseEntity<ApiResponse<Void>> updateAnnouncement(@PathVariable Long announcementId, @Valid @RequestBody UpdateAnnouncementReq req) {
    announcementUseCase.updateAnnouncement(announcementId, req);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @DeleteMapping("/{announcementId}")
  public ResponseEntity<ApiResponse<Void>> deleteAnnouncement(@PathVariable Long announcementId) {
    announcementUseCase.deleteAnnouncement(announcementId);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}