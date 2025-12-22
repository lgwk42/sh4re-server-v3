package com.process.sh4re.domain.classplacement.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;

@Repository
public interface ClassPlacementRepository extends JpaRepository<ClassPlacement, Long> {
    Optional<ClassPlacement> findTop1ByUser_UserIdOrderByClassPlacementUserSchoolYearDesc(long userId);

    List<ClassPlacement> findAllByUserId(Long userId);
}
