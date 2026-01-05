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
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Long size;

    @Column(nullable = false)
    private String fileKey;

    @Column(nullable = false)
    private String uploadUrl;

    @Column
    private String accessUrl;
}
