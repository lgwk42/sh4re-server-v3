package com.process.sh4re.domain.unit.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.subject.domain.Subject;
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
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "units")
public class Unit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "un_id", unique = true, nullable = false)
    private Long unitId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "un_created_at", nullable = false)
    private LocalDateTime unitCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "un_updated_at", nullable = false)
    private LocalDateTime unitUpdatedAt;

    @Column(name = "un_title", nullable = false)
    private String unitTitle;

    @Column(columnDefinition = "TEXT", name = "un_description", nullable = false)
    private String unitDescription;

    @Column(name = "un_order_index", nullable = false)
    private Integer unitOrderIndex;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_sub_id", referencedColumnName = "sub_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;
}