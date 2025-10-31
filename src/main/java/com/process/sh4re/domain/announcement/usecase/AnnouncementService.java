package com.process.sh4re.domain.announcement.usecase;

import java.util.List;
import java.util.Optional;

import com.process.sh4re.domain.classplacement.usecase.ClassPlacementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.announcement.domain.Announcement;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.announcement.dto.CreateAnnouncementReq;
import com.process.sh4re.domain.announcement.dto.CreateAnnouncementResponse;
import com.process.sh4re.domain.announcement.dto.GetAllAnnouncementsRes;
import com.process.sh4re.domain.announcement.dto.GetAnnouncementRes;
import com.process.sh4re.domain.announcement.dto.UpdateAnnouncementReq;
import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
import com.process.sh4re.domain.announcement.statuscode.AnnouncementStatusCode;
import com.process.sh4re.global.exception.ClassPlacementException;
import com.process.sh4re.global.exception.AnnouncementException;
import com.process.sh4re.domain.announcement.repository.AnnouncementRepository;
import com.process.sh4re.domain.auth.usecase.AuthorizationService;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class AnnouncementService {
  private final AnnouncementRepository announcementRepository;
  private final UserAuthenticationHolder holder;
  private final ClassPlacementService classPlacementService;
  private final AuthorizationService authorizationService;

  public Announcement save(Announcement announcement) {
    return announcementRepository.save(announcement);
  }

  public Optional<Announcement> findById(Long id) {
    return announcementRepository.findById(id);
  }

  public void deleteById(Long id) {
    announcementRepository.deleteById(id);
  }

  public GetAllAnnouncementsRes getAllAnnouncements() {
    User user = holder.current();
    Optional<ClassPlacement> classPlacementOpt = classPlacementService.findLatestClassPlacementByUserId(user.getId());
    if(classPlacementOpt.isEmpty()) throw ClassPlacementException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
    ClassPlacement classPlacement = classPlacementOpt.get();
    List<Announcement> announcements = announcementRepository
        .findAllByGradeAndClassNumberAndSchoolYear(
            classPlacement.getGrade(),
            classPlacement.getClassNumber(),
            classPlacement.getSchoolYear()
        );
    return GetAllAnnouncementsRes.from(announcements);
  }

  public CreateAnnouncementResponse createAnnouncement(CreateAnnouncementReq req) {
    User user = holder.current();
    Announcement newAnnouncement = req.toEntity(user.getId());
    this.save(newAnnouncement);
    return new CreateAnnouncementResponse(newAnnouncement.getId());
  }

  public GetAnnouncementRes getAnnouncement(Long id) {
    Announcement announcement = getAnnouncementById(id);
    authorizationService.requireReadAccess(announcement);
    return GetAnnouncementRes.from(announcement);
  }

  public void updateAnnouncement(Long id, UpdateAnnouncementReq req) {
    Announcement announcement = getAnnouncementById(id);
    authorizationService.requireWriteAccess(announcement);
    Announcement newAnnouncement = req.toEntity(announcement);
    this.save(newAnnouncement);
  }

  public void deleteAnnouncement(Long id) {
    Announcement announcement = getAnnouncementById(id);
    authorizationService.requireWriteAccess(announcement);
    this.deleteById(id);
  }
  
  private Announcement getAnnouncementById(Long id) {
    Optional<Announcement> announcementOpt = this.findById(id);
    if(announcementOpt.isEmpty()) throw AnnouncementException.of(AnnouncementStatusCode.ANNOUNCEMENT_NOT_FOUND);
    return announcementOpt.get();
  }
}