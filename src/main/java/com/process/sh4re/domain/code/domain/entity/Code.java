package com.process.sh4re.domain.code.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.code.domain.enums.LanguageType;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Table(name = "codes")
public class Code {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LanguageType language;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(nullable = false)
    @Builder.Default
    private Boolean isHidden = false;

    @Column(nullable = false)
    @ColumnDefault("0")
    @Builder.Default
    private Integer likeCount = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_subject_id", nullable = false)
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_user_id", nullable = false)
    private User user;

    public void update(String title, LanguageType language, String description, String content) {
        if (title != null) {
            this.title = title.trim();
        }
        if (language != null) {
            this.language = language;
        }
        if (description != null) {
            this.description = description.trim();
        }
        if (content != null) {
            this.content = content.trim();
        }
    }

    public void increaseLikeCount() {
        this.likeCount++;
    }

    public void decreaseLikeCount() {
        this.likeCount = Math.max(0, this.likeCount - 1);
    }

    public void hide() {
        this.isHidden = true;
    }

    public void unHide() {
        this.isHidden = false;
    }

    public boolean isOwner(Long userId) {
        return this.user != null && this.user.getId().equals(userId);
    }

    public static Code create(String title, LanguageType language, String description,
                              String content, Subject subject, User user) {
        return Code.builder()
                .title(title.trim())
                .language(language)
                .description(description.trim())
                .content(content.trim())
                .subject(subject)
                .user(user)
                .isHidden(false)
                .likeCount(0)
                .build();
    }
}