package com.process.sh4re.domain.subject.repository;

import com.process.sh4re.domain.subject.domain.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
//    List<Subject> findAllByAndClassNumberAndSchoolYear(int grade, int classNumber, int schoolYear);
}
