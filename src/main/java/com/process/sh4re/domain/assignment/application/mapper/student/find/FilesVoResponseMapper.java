package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FilesVoResponseMapper {
    public static FilesVo.Response fromFolders(List<Folder> folders) {
        List<FilesVo.File> files = folders.stream()
                .flatMap(folder -> folder.getFiles().stream()
                        .map(f -> FilesVo.File.builder()
                                .fileName(f.getFileName())
                                .fileContent(f.getFileContent())
                                .build())
                )
                .toList();

        return FilesVo.Response.builder()
                .files(files)
                .build();
    }

    public static FilesVo.Response fromFolder(Folder folder) {
        return fromFolders(List.of(folder));
    }

    public static FilesVo.Response fromFileList(List<com.process.sh4re.domain.assignment.domain.entity.File> fileList) {
        List<FilesVo.File> files = fileList.stream()
                .map(f -> FilesVo.File.builder()
                        .fileName(f.getFileName())
                        .fileContent(f.getFileContent())
                        .build())
                .toList();

        return FilesVo.Response.builder()
                .files(files)
                .build();
    }
}
