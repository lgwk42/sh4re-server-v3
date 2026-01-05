package com.process.sh4re.domain.assignment.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "files")
public class File {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String title;

    @Column(nullable = false)
    Long size;

    @Column(nullable = false)
    String fileKey;

    @Column(nullable = false)
    String uploadUrl;

    @Column
    String accessUrl;
}
