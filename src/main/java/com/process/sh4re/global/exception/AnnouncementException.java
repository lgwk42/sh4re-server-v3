package com.process.sh4re.global.exception;

import com.process.sh4re.domain.announcement.statuscode.AnnouncementStatusCode;

public class AnnouncementException extends ApplicationException {
    private AnnouncementException(AnnouncementStatusCode statusCode) {
        super(statusCode);
    }

    public static AnnouncementException of(AnnouncementStatusCode statusCode) {
        return new AnnouncementException(statusCode);
    }
}