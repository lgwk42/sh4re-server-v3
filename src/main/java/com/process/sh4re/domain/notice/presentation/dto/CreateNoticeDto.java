package com.process.sh4re.domain.notice.presentation.dto;

import com.process.sh4re.domain.notice.application.data.CreateNoticeData;
import com.process.sh4re.domain.notice.vo.NotAttachedFileVo;
import com.process.sh4re.domain.notice.vo.NoticeTargetVo;

import java.util.List;

public class CreateNoticeDto {
    public record Request(
        String label,
        String title,
        String content,
        Long subjectId,
        List<NoticeTargetVo> targets,
        List<NotAttachedFileVo> attachedFiles
    ) {
        public CreateNoticeData.Command toCommand(Long userId) {
            return  CreateNoticeData.Command.builder()
                .subjectId(subjectId)
                .userId(userId)
                .label(label)
                .title(title)
                .content(content)
                .targets(targets)
                .attachedFile(attachedFiles)
                .build();
      }
    }
}
