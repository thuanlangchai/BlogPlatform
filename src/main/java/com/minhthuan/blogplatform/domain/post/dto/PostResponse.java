package com.minhthuan.blogplatform.domain.post.dto;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Status;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostResponse extends BasePostResponse {
    private Long id;
    private String title;
    private String slug;
    private String content;
    private String excerpt;
    private String thumbnailUrl;
    private Status status;
    private int viewCount;
    private int likeCount;
    private int commentCount;
    private Instant publishedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private boolean likeByMe;
    private boolean bookmarkedByMe;
}
