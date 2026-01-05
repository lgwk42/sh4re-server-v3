package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetAllStudentsByClassData;
import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.domain.entity.StudentInfo;
import com.process.sh4re.domain.user.domain.entity.User;
import com.process.sh4re.domain.user.exception.notfound.ClassInfoNotFoundException;
import com.process.sh4re.domain.user.repository.ClassInfoRepository;
import com.process.sh4re.domain.user.repository.StudentInfoRepository;
import com.process.sh4re.domain.user.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetAllStudentsByClass {

    public ClassInfoRepository classInfoRepository;
    public StudentInfoRepository studentInfoRepository;
    public UserRepository userRepository;

    public GetAllStudentsByClassData.Result execute(
        GetAllStudentsByClassData.Command command
    ) {
        ClassInfo classInfo = classInfoRepository.findByYearAndGradeAndClassNumber(
            command.year(), command.grade(), command.classNumber()
        ).orElseThrow(ClassInfoNotFoundException::new);

        List<StudentInfo> studentInfoList = studentInfoRepository.findAllByClassInfo(classInfo);
        List<User> userList = studentInfoList.stream().map(StudentInfo::getUser).toList();

        return new GetAllStudentsByClassData.Result(userList);
    }
}
