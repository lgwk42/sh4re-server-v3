package com.process.sh4re.domain.announcement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.announcement.domain.Announcement;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    @Query("""
        select an
        from Announcement an
        where an.announcementGrade = :grade
            and an.announcementClassNumber = :classNumber
            and an.announcementSchoolYear = :schoolYear
    """)
    List<Announcement> findAllByAnnouncementInfo(
            @Param("grade") int grade,
            @Param("classNumber") int classNumber,
            @Param("schoolYear") int schoolYear
    );
}