package com.process.sh4re.domain.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.UserInfo;


@Repository
public interface StudentInfoRepository extends JpaRepository<UserInfo, Long> {

    List<UserInfo> findAllByUser_Id(Long userId);

    List<UserInfo> findAllByUser_IdInAndYear(List<Long> userIds, Integer year);

    List<UserInfo> findAllByClassInfo(ClassInfo classInfo);
}
