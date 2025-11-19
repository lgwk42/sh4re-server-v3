package com.process.sh4re.domain.announcement.usecase;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.process.sh4re.domain.announcement.dto.*;
import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.announcement.domain.Announcement;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
import com.process.sh4re.domain.announcement.statuscode.AnnouncementStatusCode;
import com.process.sh4re.global.exception.ClassPlacementException;
import com.process.sh4re.global.exception.AnnouncementException;
import com.process.sh4re.domain.announcement.repository.AnnouncementRepository;
import com.process.sh4re.domain.auth.usecase.AuthorizationUseCase;

@Service
@Transactional(transactionManager = "tenantTransactionManager")
@RequiredArgsConstructor
public class AnnouncementUseCase {
    private final AnnouncementRepository announcementRepository;
    private final UserAuthenticationHolder holder;
    private final ClassPlacementUseCase classPlacementUseCase;
    private final AuthorizationUseCase authorizationUseCase;

    public Announcement save(Announcement announcement) {
        return announcementRepository.save(announcement);
    }

    public Optional<Announcement> findById(Long id) {
        return announcementRepository.findById(id);
    }

    public void deleteById(Long id) {
        announcementRepository.deleteById(id);
    }

    public List<Announcement> getAllAnnouncements() {
        User user = holder.current();
        Optional<ClassPlacement> classPlacementOpt = classPlacementUseCase
                .findLatestClassPlacementByUserId(user.getUserId());
        if (classPlacementOpt.isEmpty())
            throw ClassPlacementException.of(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND);
        ClassPlacement classPlacement = classPlacementOpt.get();
        return announcementRepository
                .findAllByAnnouncementInfo(
                        classPlacement.getClassPlacementUserGrade(),
                        classPlacement.getClassPlacementUserClassNumber(),
                        classPlacement.getClassPlacementUserSchoolYear()
                );
    }

    public Long createAnnouncement(CreateAnnouncementRequest request) {
        User user = holder.current();
        Announcement newAnnouncement = request.toEntity(user);
        this.save(newAnnouncement);
        return newAnnouncement.getAnnouncementAuthor().getUserId();
    }

    public Announcement getAnnouncement(Long id) {
        Announcement announcement = getAnnouncementById(id);
        authorizationUseCase.requireReadAccess(announcement);
        return announcement;
    }

    public Map<String, String> updateAnnouncement(Long id, UpdateAnnouncementRequest request) {
        Announcement announcement = getAnnouncementById(id);
        authorizationUseCase.requireWriteAccess(announcement);
        Announcement newAnnouncement = request.toEntity(announcement);
        this.save(newAnnouncement);
        return Map.of(newAnnouncement.getAnnouncementTitle(), announcement.getAnnouncementTitle());
    }

    public void deleteAnnouncement(Long id) {
        Announcement announcement = getAnnouncementById(id);
        authorizationUseCase.requireWriteAccess(announcement);
        this.deleteById(id);
    }

    private Announcement getAnnouncementById(Long id) {
        Optional<Announcement> announcementOpt = this.findById(id);
        if (announcementOpt.isEmpty()) throw AnnouncementException
                .of(AnnouncementStatusCode.ANNOUNCEMENT_NOT_FOUND);
        return announcementOpt.get();
    }
}