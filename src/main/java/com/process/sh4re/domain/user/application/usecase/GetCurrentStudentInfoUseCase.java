package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.application.mapper.GetCurrentClassPlacementDataMapper;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.exception.notfound.UserInfoNotFoundException;
import com.process.sh4re.domain.user.repository.UserInfoRepository;
import java.time.LocalDateTime;
import java.util.Collections;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCurrentStudentInfoUseCase {

    private final UserInfoRepository userInfoRepository;

    public GetCurrentStudentInfoData.Result execute(GetCurrentStudentInfoData.Command command) {
        UserInfo userInfo = userInfoRepository.findByUser_IdInAndYear(
                        Collections.singleton(command.actor().userId()), LocalDateTime.now().getYear())
                .orElseThrow(UserInfoNotFoundException::new);

        return GetCurrentClassPlacementDataMapper.toResult(userInfo);
    }
}
