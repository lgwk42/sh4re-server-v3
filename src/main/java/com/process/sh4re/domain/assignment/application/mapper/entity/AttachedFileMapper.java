package com.process.sh4re.domain.assignment.application.mapper.entity;

import com.process.sh4re.domain.assignment.domain.entity.AttachedFile;
import com.process.sh4re.domain.assignment.vo.AttachedFilesVo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AttachedFileMapper {
    public static List<AttachedFile> toEntityList(AttachedFilesVo.Vo vo) {
        if (vo == null || vo.attachedFiles() == null) {
            return List.of();
        }

        return vo.attachedFiles().stream()
                .map(f -> {
                    AttachedFile entity = new AttachedFile();
                    entity.setId(f.id()); // 이미 DB에 존재하는 경우
                    entity.setFileName(f.title());
                    entity.setFileContent(f.url());
                    return entity;
                })
                .collect(Collectors.toList());
    }
}
