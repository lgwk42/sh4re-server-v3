package com.process.sh4re.domain.user.repository;

import com.process.sh4re.domain.user.domain.entity.UserInfo;
// ClassInfo entity was removed from the project; avoid referencing it here.
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {

    Optional<UserInfo> findByUser_IdAndGrade(Long userId, Integer grade);

    @Query("SELECT ui.id FROM UserInfo ui WHERE ui.user.id IN :userIds AND ui.year = :year")
    List<Long> findUserInfoIdsByUserIdsAndYear(@Param("userIds") List<Long> userIds, @Param("year") Integer year);

    List<UserInfo> findAllByClassNumber(Integer classNumber);

    Optional<UserInfo> findByUser_IdInAndYear(Collection<Long> userIds, Integer year);

    List<UserInfo> findAllByUser_IdInAndYear(Collection<Long> userIds, Integer year);
}
