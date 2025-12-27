package com.process.sh4re.domain.notice.presentation.dto;

import com.process.sh4re.domain.notice.application.data.UpdateNoticeData;
import com.process.sh4re.domain.notice.vo.NotAttachedFile;
import com.process.sh4re.domain.notice.vo.NoticeTarget;
import java.util.List;

public class UpdateNoticeDto {

  public record Request(
      String label,
      String title,
      String content,
      List<NoticeTarget> targets,
      List<NotAttachedFile> attachedFiles
  ) {
    public UpdateNoticeData.Command toCommand(Long noticeId, Long userId) {
      return  UpdateNoticeData.Command.builder()
          .noticeId(noticeId)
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
