package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetAllStudentsByClassData;
import com.process.sh4re.domain.user.domain.entity.UserInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.repository.UserInfoRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetAllStudentsByClass {
    public UserInfoRepository userInfoRepository;
    public UserRepository userRepository;

    public GetAllStudentsByClassData.Result execute(
        GetAllStudentsByClassData.Command command
    ) {
        List<UserInfo> userInfoList = userInfoRepository.findAllByClassNumber(command.classNumber());
        List<User> userList = userInfoList.stream().map(UserInfo::getUser).toList();

        return new GetAllStudentsByClassData.Result(userList);
    }
}
