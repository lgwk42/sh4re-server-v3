package com.process.sh4re.domain.code.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.code.domain.Code;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cm_id", unique = true, nullable = false)
    private Long commentId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "cm_created_at", nullable = false)
    private LocalDateTime commentCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "cm_updated_at", nullable = false)
    private LocalDateTime commentUpdatedAt;

    @Column(columnDefinition = "TEXT", name = "cm_content", nullable = false)
    private String commentContent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_co_id", referencedColumnName = "co_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Code code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User author;

    public void update(String content, Code code, User author) {
        this.commentContent = content;
        this.code = code;
        this.author = author;
    }

    public void edit(String content) {
        if (content != null) {
            this.commentContent = content;
        }
    }
}
