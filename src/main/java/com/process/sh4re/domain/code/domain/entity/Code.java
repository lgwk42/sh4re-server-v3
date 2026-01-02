package com.process.sh4re.domain.code.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;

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
    @Column(name = "co_id", nullable = false)
    private Long id;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "co_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "co_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "co_title", nullable = false)
    private String title;

    @Column(name = "co_language", nullable = false)
    private String language;

    @Column(columnDefinition = "TEXT", name = "co_description", nullable = false)
    private String description;

    @Column(columnDefinition = "TEXT", name = "co_content", nullable = false)
    private String content;

    @Column(name = "co_is_hidden", nullable = false)
    @Builder.Default
    private Boolean isHidden = false;

    @Column(name = "co_like_count", nullable = false)
    @ColumnDefault("0")
    @Builder.Default
    private Integer likeCount = 0;

    @Column(name = "fk_subject_id", nullable = false)
    private Long subjectId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_subject_id", insertable = false, updatable = false)
    private Subject subject;

    @Column(name = "fk_user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", insertable = false, updatable = false)
    private User owner;

    public void update(String title, String language, String description, String content) {
        if (title != null && !title.isBlank()) {
            this.title = title.trim();
        }
        if (language != null && !language.isBlank()) {
            this.language = language.trim();
        }
        if (description != null && !description.isBlank()) {
            this.description = description.trim();
        }
        if (content != null && !content.isBlank()) {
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
        return this.userId != null && this.userId.equals(userId);
    }
}