package com.process.sh4re.domain.notice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.notice.domain.entity.Notice;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
//    @Query("""
//        select an
//        from Notice an
//        where an.announcementGrade = :grade
//            and an.announcementClassNumber = :classNumber
//            and an.announcementSchoolYear = :schoolYear
//    """)
//    List<Notice> findAllByAnnouncementInfo(
//            @Param("grade") int grade,
//            @Param("classNumber") int classNumber,
//            @Param("schoolYear") int schoolYear
//    );
}