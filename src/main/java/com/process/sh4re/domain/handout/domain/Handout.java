package com.process.sh4re.domain.handout.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.domain.subject.domain.Subject;
import com.process.sh4re.domain.unit.domain.entity.Unit;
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
@Table(name = "handouts")
public class Handout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ho_id", unique = true, nullable = false)
    private Long handOutId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "ho_created_at", nullable = false)
    private LocalDateTime handOutCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "ho_updated_at", nullable = false)
    private LocalDateTime handOutUpdatedAt;

    @Column(name = "ho_title", nullable = false)
    private String handOutTitle;

    @Column(name = "ho_description", nullable = false)
    private String handOutDescription;

    @Column(name = "ho_file_url")
    private String handOutFileUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_sub_id", referencedColumnName = "sub_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Subject subject;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_un_id", referencedColumnName = "un_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Unit unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;
}