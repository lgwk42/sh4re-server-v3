package com.process.sh4re.domain.user.repository;

import com.process.sh4re.domain.user.domain.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @deprecated Methods moved to {@link UserInfoRepository}. Keep this shim temporarily
 * for backwards compatibility; remove after migration is confirmed.
 */
@Repository
@Deprecated
public interface StudentInfoRepository extends JpaRepository<UserInfo, Long> {
}
