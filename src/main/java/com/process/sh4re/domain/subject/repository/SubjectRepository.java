package com.process.sh4re.domain.subject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.subject.domain.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findAllByGradeAndClassNumberAndSchoolYear(int grade, int classNumber, int schoolYear);
}
