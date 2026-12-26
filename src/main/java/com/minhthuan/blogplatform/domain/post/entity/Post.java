package com.minhthuan.blogplatform.domain.post.entity;

import com.minhthuan.blogplatform.domain.category.entity.Category;
import com.minhthuan.blogplatform.domain.image.entity.Image;
import com.minhthuan.blogplatform.domain.user.entity.BaseEntity;
import com.minhthuan.blogplatform.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import java.time.Instant;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "posts")
@SQLDelete(sql = """
            UPDATE posts SET deleted_at = NOW() WHERE id = ?
        """)
@SQLRestriction("deleted_at IS NULL")
public class Post extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "varchar(255) not null")
    private String title;
    @Column(columnDefinition = "varchar(280) unique")
    private String slug;
    @Column(columnDefinition = "longtext not null")
    private String content;
    @Column(columnDefinition = "varchar(500)")
    private String excerpt;
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Status status = Status.DRAFT;
    @Builder.Default
    private int viewCount = 0;
    @Builder.Default
    private int likeCount = 0;
    private Instant publishedAt;
//    private Instant createdAt;
//    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @ManyToOne
    @JoinColumn(name = "thumbnail_id")
    private Image image;

    @ManyToOne
    @JoinColumn(name="author_id", nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
