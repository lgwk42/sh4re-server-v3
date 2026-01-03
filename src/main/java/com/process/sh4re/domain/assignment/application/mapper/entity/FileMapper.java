package com.process.sh4re.domain.assignment.application.mapper.entity;

import com.process.sh4re.domain.assignment.domain.entity.File;
import com.process.sh4re.domain.assignment.domain.entity.MySubmission;
import com.process.sh4re.domain.assignment.vo.FilesVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FileMapper {
    public static List<File> toEntityList(FilesVo.Vo filesVo, MySubmission mySubmission) {
        return filesVo.files().stream()
                .map(fv -> File.builder()
                        .fileName(fv.fileName())
                        .fileContent(fv.fileContent())
                        .submission(mySubmission)
                        .build())
                .collect(Collectors.toList());
    }
}
