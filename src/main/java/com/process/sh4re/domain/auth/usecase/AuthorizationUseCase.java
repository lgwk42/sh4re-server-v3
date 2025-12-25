package com.process.sh4re.domain.auth.usecase;

import java.util.List;

import com.process.sh4re.domain.assignment.usecase.AssignmentValidationUseCase;
import com.process.sh4re.domain.auth.domain.Role;
import com.process.sh4re.domain.classplacement.usecase.ClassPlacementUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.process.sh4re.global.util.UserAuthenticationHolder;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.announcement.domain.Announcement;
import com.process.sh4re.domain.assignment.domain.entity.Assignment;
import com.process.sh4re.domain.classplacement.domain.ClassPlacement;
import com.process.sh4re.domain.code.domain.Code;
import com.process.sh4re.domain.handout.domain.Handout;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.unit.domain.Unit;
import com.process.sh4re.global.exception.AuthException;
import com.process.sh4re.domain.auth.statuscode.AuthStatusCode;

@Service
@RequiredArgsConstructor
public class AuthorizationUseCase {

    private final UserAuthenticationHolder holder;
    private final ClassPlacementUseCase classPlacementUseCase;
    private final AssignmentValidationUseCase assignmentValidationUseCase;

    // =============== Subject 권한 검사 ===============
    public void requireReadAccess(Subject subject) {
        User user = holder.current();
        if (!canAccessSubject(subject, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Subject subject) {
        requireReadAccess(subject);
        User user = holder.current();
        if (!subject.getUser().getUserId().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== Assignment 권한 검사 ===============
    public void requireReadAccess(Assignment assignment) {
        User user = holder.current();
        if (!canAccessAssignment(assignment, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Assignment assignment) {
        requireReadAccess(assignment);
        User user = holder.current();
        if (!assignment.getAssignmentAuthor().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== Unit 권한 검사 ===============
    public void requireReadAccess(Unit unit) {
        User user = holder.current();
        if (!canAccessUnit(unit, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Unit unit) {
        requireReadAccess(unit);
        User user = holder.current();
        if (!unit.getUser().getUserId().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== Code 권한 검사 ===============
    public void requireReadAccess(Code code) {
        User user = holder.current();
        if (!canAccessCode(code, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Code code) {
        requireReadAccess(code);
        User user = holder.current();
        if (!code.getUser().getUserId().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== Handout 권한 검사 ===============
    public void requireReadAccess(Handout handout) {
        User user = holder.current();
        if (!canAccessHandout(handout, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Handout handout) {
        requireReadAccess(handout);
        User user = holder.current();
        if (!handout.getUser().getUserId().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== ClassPlacement 권한 검사 ===============
    public void requireAccess(ClassPlacement classPlacement) {
        User user = holder.current();
        if (!canAccessClassPlacement(classPlacement, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== Announcement 권한 검사 ===============
    public void requireReadAccess(Announcement announcement) {
        User user = holder.current();
        if (!canAccessAnnouncement(announcement, user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    public void requireWriteAccess(Announcement announcement) {
        requireReadAccess(announcement);
        User user = holder.current();
        if (!announcement.getAnnouncementAuthor().getUserId().equals(user.getUserId()) && !isAdminOrTeacher(user)) {
            throw AuthException.of(AuthStatusCode.PERMISSION_DENIED);
        }
    }

    // =============== 내부 권한 검사 로직 ===============
    private boolean isAdminOrTeacher(User user) {
        return user.getUserRole() == Role.ADMIN || user.getUserRole() == Role.TEACHER;
    }

    private boolean canAccessSubject(Subject subject, User user) {
        if (isAdminOrTeacher(user)) return true;
        if (subject.getUser().getUserId().equals(user.getUserId())) return true;

        List<ClassPlacement> classPlacements = classPlacementUseCase.findAllByUserId(user.getUserId());
        return classPlacements.stream()
                .anyMatch(cp ->
                        subject.getSubjectGrade().equals(cp.getClassPlacementUserGrade()) &&
                                subject.getClassPlacement().getClassPlacementUserClassNumber()
                                        .equals(cp.getClassPlacementUserClassNumber()) &&
                                subject.getClassPlacement().getClassPlacementUserSchoolYear()
                                        .equals(cp.getClassPlacementUserSchoolYear())
                );
    }

    private boolean canAccessAssignment(Assignment assignment, User user) {
        if (isAdminOrTeacher(user)) return true;
        return canAccessSubject(assignment.getAssignmentSubject(), user);
    }

    private boolean canAccessUnit(Unit unit, User user) {
        if (isAdminOrTeacher(user)) return true;
        if (unit.getUser().getUserId().equals(user.getUserId())) return true;
        return canAccessSubject(unit.getSubject(), user);
    }

    private boolean canAccessCode(Code code, User user) {
        if (isAdminOrTeacher(user)) return true;
        if (code.getUser().getUserId().equals(user.getUserId())) return true;
        if (code.getAssignment() != null
                && assignmentValidationUseCase.isOverdue(code.getAssignment().getAssignmentId()))
            return true;
        return false;
    }

    private boolean canAccessHandout(Handout handout, User user) {
        if (isAdminOrTeacher(user)) return true;
        return canAccessSubject(handout.getSubject(), user);
    }

    private boolean canAccessClassPlacement(ClassPlacement classPlacement, User user) {
        if (isAdminOrTeacher(user)) return true;
        return classPlacement.getUser().getUserId().equals(user.getUserId());
    }

    private boolean canAccessAnnouncement(Announcement announcement, User user) {
        if (isAdminOrTeacher(user)) return true;
        if (announcement.getAnnouncementAuthor().getUserId().equals(user.getUserId())) return true;

        // 같은 학년/반 학생들은 공지사항 읽기 가능
        List<ClassPlacement> classPlacements = classPlacementUseCase.findAllByUserId(user.getUserId());
        return classPlacements.stream()
                .anyMatch(cp ->
                        announcement.getAnnouncementGrade().equals(cp.getClassPlacementUserGrade()) &&
                                announcement.getClassNumber().equals(cp.getClassNumber()) &&
                                announcement.getSchoolYear().equals(cp.getSchoolYear())
                );
    }

    // =============== Public 권한 체크 메소드들 ===============
    public boolean canAccessSubject(Subject subject) {
        return canAccessSubject(subject, holder.current());
    }

    public boolean canAccessAssignment(Assignment assignment) {
        return canAccessAssignment(assignment, holder.current());
    }

    public boolean canAccessUnit(Unit unit) {
        return canAccessUnit(unit, holder.current());
    }

    public boolean canAccessCode(Code code) {
        return canAccessCode(code, holder.current());
    }

    public boolean canAccessHandout(Handout handout) {
        return canAccessHandout(handout, holder.current());
    }

    public boolean canAccessAnnouncement(Announcement announcement) {
        return canAccessAnnouncement(announcement, holder.current());
    }
}