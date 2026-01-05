package com.process.sh4re.domain.code.domain.enums;

import com.process.sh4re.domain.code.exception.InvalidLanguageTypeException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum LanguageType {
    PYTHON("파이썬", "Python", "py"),
    JAVA("자바", "Java", "java"),
    JAVASCRIPT("자바스크립트", "JavaScript", "js"),
    KOTLIN("코틀린", "Kotlin", "kt"),
    C("C", "C", "c"),
    CPP("C++", "C++", "cpp"),
    CS("C#", "C#", "cs"),
    HTML("HTML", "HTML", "html"),
    CSS("CSS", "CSS", "css"),
    SQL("SQL", "SQL", "sql");

    private final String koreanLanguageName;
    private final String englishLanguageName;
    private final String fileNameExtension;

    public static LanguageType fromString(String language) {
        if (language == null || language.trim().isEmpty()) {
            throw new InvalidLanguageTypeException();
        }
        
        try {
            return LanguageType.valueOf(language.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            throw new InvalidLanguageTypeException(e);
        }
    }
}
