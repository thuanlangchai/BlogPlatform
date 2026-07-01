package com.minhthuan.blogplatform.domain.image.entity;

import com.minhthuan.blogplatform.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SoftDelete;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "images")
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "varchar(500) not null")
    private String url;
    @Column(name = "file_name", columnDefinition = "varchar(255) not null")
    private String fileName;
    @Column(name = "mime_type", columnDefinition = "varchar(50) not null")
    private String mimeType;
    @Column(name = "size_bytes", nullable = false)
    private Long sizeBytes;
    @ManyToOne
    @JoinColumn(name = "uploaded_by", nullable = false)
    private User user;
    @Column(nullable = false)
    private Instant createdAt;
}
