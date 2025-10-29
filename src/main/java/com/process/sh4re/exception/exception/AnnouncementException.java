package com.process.sh4re.exception.exception;

import com.process.sh4re.exception.status_code.AnnouncementStatusCode;

public class AnnouncementException extends ApplicationException {
  private AnnouncementException(AnnouncementStatusCode statusCode) {
    super(statusCode);
  }

  public static AnnouncementException of(AnnouncementStatusCode statusCode) {
    return new AnnouncementException(statusCode);
  }
}