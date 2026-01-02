package com.process.sh4re.domain.code.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.subject.domain.entity.Subject;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Table(name = "codes")
public class Code {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "co_id", nullable = false)
    private Long codeId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "co_created_at", nullable = false)
    private LocalDateTime codeCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "co_updated_at", nullable = false)
    private LocalDateTime codeUpdatedAt;

    @Column(name = "co_title", nullable = false)
    private String codeTitle;

    @Column(name = "co_language", nullable = false)
    private String codeLanguage;

    @Column(columnDefinition = "TEXT", name = "co_description", nullable = false)
    private String codeDescription;

    @Column(columnDefinition = "TEXT", name = "co_content", nullable = false)
    private String codeContent;

    @Column(name = "co_is_hidden", nullable = false)
    @Builder.Default
    private Boolean isHidden = false;

    @Column(name = "co_like_count", nullable = false)
    @ColumnDefault("0")
    @Builder.Default
    private Integer likeCount = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_subject_id", nullable = false)
    private Subject subject;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    public void update(String title, String language, String description, String content) {
        if (title != null && !title.isBlank()) {
            this.codeTitle = title.trim();
        }
        if (language != null && !language.isBlank()) {
            this.codeLanguage = language.trim();
        }
        if (description != null && !description.isBlank()) {
            this.codeDescription = description.trim();
        }
        if (content != null && !content.isBlank()) {
            this.codeContent = content.trim();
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
        return this.ownerId != null && this.ownerId.equals(userId);
    }
}