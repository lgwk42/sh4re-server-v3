package com.process.sh4re.domain.assignment.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;

public enum ContentType {

    PDF("application/pdf"),
    JPG("image/jpeg"),
    PNG("image/png"),
    ZIP("application/zip"),
    TXT("text/plain");

    private static final Map<String, ContentType> CACHE =
            Map.ofEntries(
                    Map.entry("application/pdf", PDF),
                    Map.entry("image/jpeg", JPG),
                    Map.entry("image/png", PNG),
                    Map.entry("application/zip", ZIP),
                    Map.entry("text/plain", TXT)
            );

    private final String mimeType;

    ContentType(String mimeType) {
        this.mimeType = mimeType;
    }

    @JsonValue
    public String getMimeType() {
        return mimeType;
    }

    @JsonCreator
    public static ContentType from(String value) {
        ContentType type = CACHE.get(value.toLowerCase());
        if (type == null) {
            throw new IllegalArgumentException("지원하지 않는 Content-Type입니다.");
        }
        return type;
    }
}
