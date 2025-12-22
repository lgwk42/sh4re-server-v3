package com.process.sh4re.domain.announcement.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.process.sh4re.domain.auth.domain.User;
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
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "announcements")
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "an_id", unique = true, nullable = false)
    private Long announcementId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "an_created_at", nullable = false)
    private LocalDateTime announcementCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "an_updated_at", nullable = false)
    private LocalDateTime announcementUpdatedAt;

    @Column(name = "an_label", nullable = false)
    private String announcementLabel;

    @Column(name = "an_title", nullable = false)
    private String announcementTitle;

    @Column(name = "an_content", nullable = false)
    private String announcementContent;

    @Column(name = "an_school_year", nullable = false)
    private Integer announcementSchoolYear;

    @Column(name = "an_grade", nullable = false)
    private Integer announcementGrade;

    @Column(name = "an_class_number", nullable = false)
    private Integer announcementClassNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User announcementAuthor;
}