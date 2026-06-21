package com.minhthuan.blogplatform.domain.post.dto;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostSummaryResponse {
    private Long id;
    private String title;
    private String slug;
    private String excerpt;
    private String thumbnailUrl;
    private PublicUserResponse author;
    private CategoryResponse category;
    private int viewCount;
    private int likeCount;
    private Instant publishedAt;
}
