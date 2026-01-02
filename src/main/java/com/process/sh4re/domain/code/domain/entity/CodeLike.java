package com.process.sh4re.domain.code.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "code_likes", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"code_id", "user_id"})
    }
)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CodeLike {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "col_id", unique = true, nullable = false)
    private Long codeLikeId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "col_created_at", nullable = false)
    private LocalDateTime codeLikeCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "col_updated_at", nullable = false)
    private LocalDateTime codeLikeUpdatedAt;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_co_id", referencedColumnName = "co_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Code code;

    public boolean isOwner(Long userId) {
        return this.ownerId.equals(userId);
    }
}