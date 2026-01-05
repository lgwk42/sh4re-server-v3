package com.process.sh4re.domain.user.repository;

import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ClassInfoRepository extends JpaRepository<ClassInfo, Long> {

    Optional<ClassInfo> findByYearAndGradeAndClassNumber(Integer year, Integer grade, Integer classNumber);
}
