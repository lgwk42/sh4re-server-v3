package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetCurrentStudentInfoData;
import com.process.sh4re.domain.user.application.mapper.GetCurrentClassPlacementDataMapper;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.exception.notfound.StudentInfoNotFoundException;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCurrentStudentInfoUseCase {

    private final StudentInfoRepository studentInfoRepository;

    public GetCurrentStudentInfoData.Result execute(GetCurrentStudentInfoData.Command command) {
        List<UserInfo> userInfoList = studentInfoRepository.findAllByUser_Id(command.actor().userId());
        UserInfo userInfo = userInfoList.stream()
            .filter(s -> s.getYear() == LocalDateTime.now().getYear())
            .findAny().orElseThrow(StudentInfoNotFoundException::new);

        return GetCurrentClassPlacementDataMapper.toResult(userInfo);
    }
}
