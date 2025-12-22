package com.process.sh4re.domain.code.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_co_id", referencedColumnName = "co_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Code code;
}