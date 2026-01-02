package com.process.sh4re.domain.code.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SortType {
    RECENT("RECENT"),
    POPULAR("POPULAR");

    private final String value;

    public static SortType from(String value) {
        if (value == null) {
            return RECENT; // default value
        }
        
        for (SortType sortType : SortType.values()) {
            if (sortType.value.equalsIgnoreCase(value)) {
                return sortType;
            }
        }
        
        throw new IllegalArgumentException("Invalid sort type: " + value);
    }
}
