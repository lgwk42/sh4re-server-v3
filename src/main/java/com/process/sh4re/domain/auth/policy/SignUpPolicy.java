package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.exception.badrequest.WrongClassNumberFormatException;
import com.process.sh4re.domain.auth.exception.badrequest.WrongGradeFormatException;
import com.process.sh4re.domain.auth.exception.badrequest.WrongStudentNumberFormatException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignUpPolicy {
    private final UsernamePolicy usernamePolicy;
    private final PasswordPolicy passwordPolicy;
    private final EmailPolicy emailPolicy;
    private final NamePolicy namePolicy;

    private static final int MIN_GRADE = 1;
    private static final int MAX_GRADE = 3;

    private static final int MIN_CLASS = 1;
    private static final int MAX_CLASS = 99;

    private static final int MIN_STUDENT_NUMBER = 1;
    private static final int MAX_STUDENT_NUMBER = 99;

    public void verifyAll(
            String username,
            String password,
            String email,
            String name,
            Integer grade,
            Integer classNumber,
            Integer studentNumber
    ) {
        usernamePolicy.verifyForm(username);
        usernamePolicy.ensureNotExists(username);

        passwordPolicy.verifyForm(password);

        emailPolicy.verifyForm(email);
        emailPolicy.ensureNotExists(email);

        namePolicy.verifyForm(name);

        verifyStudentInfo(grade, classNumber, studentNumber);
    }

    private void verifyStudentInfo(
            Integer grade,
            Integer classNumber,
            Integer studentNumber
    ) {
        verifyGrade(grade);
        verifyClassNumber(classNumber);
        verifyStudentNumber(studentNumber);
    }

    private void verifyGrade(Integer grade) {
        if (grade == null || grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new WrongGradeFormatException();
        }
    }

    private void verifyClassNumber(Integer classNumber) {
        if (classNumber == null || classNumber < MIN_CLASS || classNumber > MAX_CLASS) {
            throw new WrongClassNumberFormatException();
        }
    }

    private void verifyStudentNumber(Integer studentNumber) {
        if (studentNumber == null
                || studentNumber < MIN_STUDENT_NUMBER
                || studentNumber > MAX_STUDENT_NUMBER) {
            throw new WrongStudentNumberFormatException();
        }
    }
}
