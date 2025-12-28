package com.process.sh4re.domain.handout.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "handout_files")
public class HandoutFile {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hf_id", unique = true, nullable = false)
    private Long handoutFileId;

    @CreationTimestamp
    @JsonIgnore
    @Column(name = "hf_created_at", nullable = false)
    private LocalDateTime handoutFileCreatedAt;

    @UpdateTimestamp
    @JsonIgnore
    @Column(name = "hf_updated_at", nullable = false)
    private LocalDateTime handoutFileUpdatedAt;

    @Column(name = "hf_title", nullable = false)
    private String handoutFileTitle;

    @Column(name = "hf_filename", nullable = false)
    private String handoutFilename;

    @Column(name = "hf_content_type", nullable = false)
    private String handoutFileContentType;

    @Column(name = "hf_size", nullable = false)
    private Long handoutFileSize;

    @Column(name = "hf_s3_key", nullable = false)
    private String handoutFileS3Key;

    @Column(name = "hf_order_index", nullable = false)
    @Builder.Default
    private Integer handoutFileOrderIndex = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_ho_id", referencedColumnName = "ho_id", insertable = false, updatable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Handout handout;
}
