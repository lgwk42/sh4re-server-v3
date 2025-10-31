package com.process.sh4re.domain.auth.usecase;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.global.tenant.TenantContext;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.dto.GetMyInfoResponse;
import com.process.sh4re.domain.auth.dto.SetThemeReq;
import com.process.sh4re.global.exception.UserException;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.exception.AuthException;
import com.process.sh4re.domain.assignment.statuscode.UserStatusCode;
import com.process.sh4re.domain.auth.repository.UserRepository;
import com.process.sh4re.domain.classplacement.usecase.ClassPlacementService;

@Service
@Transactional(transactionManager="mainTransactionManager")
@RequiredArgsConstructor
public class UserUseCase {

  private final UserRepository userRepository;
  private final UserAuthenticationHolder holder;
  private final ClassPlacementService classPlacementService;

  public Optional<User> findByUsername(String username) {
    return userRepository.findByUsername(username);
  }

  public Optional<User> findById(Long id) {
    return userRepository.findById(id);
  }

  public User save(User user) {
    return userRepository.save(user);
  }

  public GetMyInfoResponse getMyInfo() {
    User user = holder.current();
    
    TenantContext.setTenantId(user.getSchool().getTenantId());
    
    Optional<ClassPlacement> classPlacement = classPlacementService.findLatestClassPlacementByUserId(user.getId());
    
    return GetMyInfoResponse.from(user, classPlacement.orElse(null));
  }

  public void setTheme(SetThemeReq setThemeReq) {
    User user = holder.current();
    user.setTheme(setThemeReq.getThemeEnum());
    this.save(user);
  }

  public void validateUsername(String username) {
    boolean isUsernameExist = findByUsername(username).isPresent();
    if(isUsernameExist) throw AuthException.of(AuthStatusCode.ALREADY_EXISTS_USERNAME);
  }

  public User getUserOrElseThrow(Long userId) {
    Optional<User> authorOpt = this.findById(userId);
    if(authorOpt.isEmpty()) throw UserException.of(UserStatusCode.USER_NOT_FOUND);
    return authorOpt.get();
  }
}
