package com.process.sh4re.domain.group.domain.entity;

import com.process.sh4re.domain.user.domain.entity.UserInfo;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "user_groups",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"fk_user_info_id", "fk_group_id"}
        )
)
public class UserGroup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_user_info_id")
    UserInfo userInfo;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @JoinColumn(name = "fk_group_id")
    Group group;
}
