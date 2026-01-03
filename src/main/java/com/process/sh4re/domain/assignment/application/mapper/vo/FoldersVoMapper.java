package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import com.process.sh4re.domain.assignment.vo.FoldersVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FoldersVoMapper {
    public static FoldersVo.Vo toVo(List<Folder> folders) {
        return FoldersVo.Vo.builder()
                .folders(folders.stream()
                        .map(f -> FoldersVo.Folder.builder()
                                .folderName(f.getFolderName())
                                .files(FilesVo.Vo.builder()
                                        .files(f.getFiles().stream()
                                                .map(file -> FilesVo.File.builder()
                                                        .fileName(file.getFileName())
                                                        .fileContent(file.getFileContent())
                                                        .build())
                                                .toList())
                                        .build())
                                .folders(toVo(f.getSubFolders()))
                                .build())
                        .toList())
                .build();
    }
}
