package com.process.sh4re.domain.school.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.process.sh4re.domain.school.domain.School;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
    // School 조회 - tenantId
    Optional<School> findByCode(String code);
    Optional<School> findByTenantId(String tenantId);
}