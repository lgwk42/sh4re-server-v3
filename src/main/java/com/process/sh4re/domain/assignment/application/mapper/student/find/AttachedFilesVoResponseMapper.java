package com.process.sh4re.domain.assignment.application.mapper.student.find;

import com.process.sh4re.domain.assignment.domain.entity.AttachedFile;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AttachedFilesVoResponseMapper {
    public static AttachedFilesVo.Response toResponse(List<AttachedFile> attachedFiles) {
        List<AttachedFilesVo.AttachedFile> files = attachedFiles.stream()
                .map(f -> AttachedFilesVo.AttachedFile.builder()
                        .id(f.getId())
                        .title(f.getFileName())
                        .url(f.getFileContent()) // URL 혹은 실제 파일 경로
                        .build())
                .toList();

        return AttachedFilesVo.Response.builder()
                .attachedFiles(files)
                .build();
    }
}
