package com.process.sh4re.domain.assignment.application.mapper.vo;

import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FilesVoMapper {
    public static FilesVo.Vo fromFolders(List<Folder> folders) {
        List<FilesVo.File> files = folders.stream()
                .flatMap(folder -> folder.getFiles().stream()
                        .map(f -> FilesVo.File.builder()
                                .fileName(f.getFileName())
                                .fileContent(f.getFileContent())
                                .build())
                )
                .toList();

        return FilesVo.Vo.builder()
                .files(files)
                .build();
    }

    public static FilesVo.Vo fromFolder(Folder folder) {
        return fromFolders(List.of(folder));
    }

    public static FilesVo.Vo fromFileList(List<com.process.sh4re.domain.assignment.domain.entity.File> fileList) {
        List<FilesVo.File> files = fileList.stream()
                .map(f -> FilesVo.File.builder()
                        .fileName(f.getFileName())
                        .fileContent(f.getFileContent())
                        .build())
                .toList();

        return FilesVo.Vo.builder()
                .files(files)
                .build();
    }
}
