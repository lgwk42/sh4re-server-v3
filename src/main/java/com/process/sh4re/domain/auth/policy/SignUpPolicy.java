package com.process.sh4re.domain.auth.policy;

import com.process.sh4re.domain.auth.application.data.SignUpData;
import com.process.sh4re.domain.auth.exception.badrequest.WrongClassNumberFormatException;
import com.process.sh4re.domain.auth.exception.badrequest.WrongGradeFormatException;
import com.process.sh4re.domain.auth.exception.badrequest.WrongStudentNumberFormatException;
import com.process.sh4re.domain.auth.exception.notfound.TenantIdNotFoundException;
import com.process.sh4re.domain.school.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SignUpPolicy {
    private final UsernamePolicy usernamePolicy;
    private final PasswordPolicy passwordPolicy;
    private final EmailPolicy emailPolicy;
    private final NamePolicy namePolicy;
    private final SchoolRepository schoolRepository;

    private static final int MIN_GRADE = 1;
    private static final int MAX_GRADE = 3;

    private static final int MIN_CLASS = 1;
    private static final int MAX_CLASS = 99;

    private static final int MIN_STUDENT_NUMBER = 1;
    private static final int MAX_STUDENT_NUMBER = 99;

    public void verifyAll(SignUpData.Command command) {
        usernamePolicy.verifyForm(command.username());
        usernamePolicy.ensureNotExists(command.username());

        passwordPolicy.verifyForm(command.password());

        emailPolicy.verifyForm(command.email());
        emailPolicy.ensureNotExists(command.email());

        namePolicy.verifyForm(command.name());

        verifyStudentInfo(command.grade(), command.classNumber(), command.studentNumber());

        verifyTenantId(command.tenantId());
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

    private void verifyTenantId(Long tenantId) {
        schoolRepository.findSchoolByTenantId(tenantId)
                .orElseThrow(TenantIdNotFoundException::new);
    }
}
