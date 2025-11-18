package com.process.sh4re.domain.announcement.domain;

import com.process.sh4re.domain.auth.domain.User;
import com.process.sh4re.global.domain.Base;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "announcements")
public class Announcement extends Base {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "an_id", unique = true, nullable = false)
    private Long announcementId;

    @Column(name = "an_label", nullable = false)
    private String announcementLabel;

    @Column(name = "an_title", nullable = false)
    private String announcementTitle;

    @Column(name = "an_author", nullable = false)
    private String announcementAuthor;

    @Column(name = "an_content", nullable = false)
    private String announcementContent;

    @Column(name = "an_school_year", nullable = false)
    private Integer announcementSchoolYear;

    @Column(name = "an_grade", nullable = false)
    private Integer announcementGrade;

    @Column(name = "an_class_number", nullable = false)
    private Integer announcementClassNumber;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "fk_u_id", referencedColumnName = "u_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;
}