package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.domain.entity.Folder;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import com.process.sh4re.domain.assignment.vo.FoldersVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FoldersVoResponseMapper {
    public static FoldersVo.Response toResponse(List<Folder> folders) {
        return FoldersVo.Response.builder()
                .folders(folders.stream()
                        .map(f -> FoldersVo.Folder.builder()
                                .folderName(f.getFolderName())
                                .files(FilesVo.Response.builder()
                                        .files(f.getFiles().stream()
                                                .map(file -> FilesVo.File.builder()
                                                        .fileName(file.getFileName())
                                                        .fileContent(file.getFileContent())
                                                        .build())
                                                .toList())
                                        .build())
                                .folders(toResponse(f.getSubFolders()))
                                .build())
                        .toList())
                .build();
    }
}
