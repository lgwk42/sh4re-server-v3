package com.process.sh4re.domain.user.application.usecase;

import com.process.sh4re.domain.user.application.data.GetOrCreateClassInfoData;
import com.process.sh4re.domain.user.domain.entity.ClassInfo;
import com.process.sh4re.domain.user.repository.ClassInfoRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class GetOrCreateClassInfoUseCase {

    private final ClassInfoRepository classInfoRepository;

    public GetOrCreateClassInfoData.Result execute(GetOrCreateClassInfoData.Command command) {
        Optional<ClassInfo> classInfo = classInfoRepository.findByYearAndGradeAndClassNumber(
            command.year(), command.grade(), command.classNumber()
        );

        if(classInfo.isPresent()) return new GetOrCreateClassInfoData.Result(classInfo.get());

        ClassInfo newClassInfo = ClassInfo.builder()
            .year(command.year())
            .grade(command.grade())
            .classNumber(command.classNumber())
            .build();

        classInfoRepository.save(newClassInfo);
        return new GetOrCreateClassInfoData.Result(newClassInfo);
    }
}
