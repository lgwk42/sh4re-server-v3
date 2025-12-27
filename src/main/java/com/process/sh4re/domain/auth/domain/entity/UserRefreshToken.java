package com.process.sh4re.domain.auth.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.user.domain.entity.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_refresh_tokens")
public class UserRefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "urt_id", unique = true, nullable = false)
    private Long userRefreshTokenId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "urt_created_at", nullable = false)
    private LocalDateTime userRefreshTokenCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "urt_updated_at", nullable = false)
    private LocalDateTime userRefreshTokenUpdatedAt;

    @Column(name = "urt_refresh_token", nullable = false)
    private String userRefreshToken;

    @Column(name = "urt_expiry_date", nullable = false)
    private Date userRefreshyTokenExpiryDate;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", updatable = false, insertable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;
}