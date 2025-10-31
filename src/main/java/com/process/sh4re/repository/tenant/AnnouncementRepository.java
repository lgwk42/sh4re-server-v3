package com.process.sh4re.repository.tenant;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.announcement.domain.Announcement;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
  List<Announcement> findAllByGradeAndClassNumberAndSchoolYear(int grade, int classNumber, int schoolYear);
}