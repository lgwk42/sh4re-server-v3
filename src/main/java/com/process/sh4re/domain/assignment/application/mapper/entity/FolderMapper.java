package com.process.sh4re.domain.assignment.application.mapper.entity;

import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.vo.FoldersVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FolderMapper {
    public static List<Folder> toEntityList(FoldersVo.Vo foldersVo, MySubmission submission) {
        return foldersVo.folders().stream()
                .map(fv -> toEntity(fv, submission))
                .collect(Collectors.toList());
    }

    public static Folder toEntity(FoldersVo.Folder folderVo, MySubmission submission) {
        Folder folder = Folder.builder()
                .folderName(folderVo.folderName())
                .submission(submission)
                .files(FileMapper.toEntityList(folderVo.files(), submission)) // Files 변환
                .subFolders(toEntityList(folderVo.folders(), submission))          // 재귀: 하위 폴더 변환
                .build();
        return folder;
    }
}
