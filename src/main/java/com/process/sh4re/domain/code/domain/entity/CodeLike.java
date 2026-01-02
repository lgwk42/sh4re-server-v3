package com.process.sh4re.domain.code.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "code_likes", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"fk_co_id", "user_id"})
    }
)
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CodeLike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "col_id", unique = true, nullable = false)
    private Long likeId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "col_created_at", nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "col_updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @Column(name = "fk_co_id", nullable = false)
    private Long codeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_co_id", referencedColumnName = "co_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Code code;

    public boolean isOwner(Long userId) {
        return this.userId != null && this.userId.equals(userId);
    }
}