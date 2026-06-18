package com.minhthuan.blogplatform.domain.post.entity;

import com.minhthuan.blogplatform.domain.category.entity.Category;
import com.minhthuan.blogplatform.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SoftDelete;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "posts")
@SoftDelete(columnName = "is_deleted")
public class Post {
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
    private Status status = Status.DRAFT;
    @Builder.Default
    private int viewCount = 0;
    @Builder.Default
    private int likeCount = 0;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

    @ManyToOne
    @JoinColumn(name="author_id", nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
