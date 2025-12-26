package com.process.sh4re.domain.notice.presentation.dto;

import com.process.sh4re.domain.notice.presentation.vo.AttachedFile;
import com.process.sh4re.domain.notice.vo.NoticeTarget;
import java.util.List;

public class CreatNoticeDto {

  public record Request(
      String title,
      String content,
      Long subjectId,
      List<NoticeTarget> targets,
      List<AttachedFile> attachedFiles
  ) {}
}
