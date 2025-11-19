package com.process.sh4re.domain.auth.usecase;

import java.util.Map;
import java.util.Optional;

import com.process.sh4re.domain.auth.dto.SetThemeRequest;
import com.process.sh4re.domain.classplacement.statuscode.ClassPlacementStatusCode;
import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
import com.process.sh4re.global.exception.ClassPlacementException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.global.tenant.TenantContext;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.auth.dto.GetMyInfoResponse;
import com.process.sh4re.global.exception.UserException;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;
import com.process.sh4re.global.exception.AuthException;
import com.process.sh4re.domain.assignment.statuscode.UserStatusCode;
import com.process.sh4re.domain.auth.repository.UserRepository;

@Service
@Transactional(transactionManager = "mainTransactionManager")
@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;
    private final UserAuthenticationHolder holder;
    private final ClassPlacementUseCase classPlacementUseCase;

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public Map<User, ClassPlacement> getMyInfo() {
        User user = holder.current();

        TenantContext.setTenantId(user.getUserSchool().getSchoolTenantId());

        ClassPlacement classPlacement = classPlacementUseCase.findLatestClassPlacementByUserId(user.getUserId())
                .orElseThrow(() -> new ClassPlacementException(ClassPlacementStatusCode.CLASS_PLACEMENT_NOT_FOUND));

        return Map.of(user, classPlacement);
    }

    public void setUserTheme(SetThemeRequest setThemeRequest) {
        User user = holder.current();
        user.setUserTheme(setThemeRequest.getThemeEnum());
        this.save(user);
    }

    public void validateUsername(String username) {
        boolean isUsernameExist = findByUsername(username).isPresent();
        if (isUsernameExist) throw AuthException.of(AuthStatusCode.ALREADY_EXISTS_USERNAME);
    }

    public User getUserOrElseThrow(Long userId) {
        Optional<User> authorOpt = this.findById(userId);
        if (authorOpt.isEmpty()) throw UserException.of(UserStatusCode.USER_NOT_FOUND);
        return authorOpt.get();
    }
}
