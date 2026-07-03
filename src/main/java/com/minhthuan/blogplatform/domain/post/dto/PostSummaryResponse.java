package com.minhthuan.blogplatform.domain.post.dto;


import lombok.*;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostSummaryResponse extends BasePostResponse {
    private Long id;
    private String title;
    private String slug;
    private String excerpt;
    private String thumbnailUrl;
    private int viewCount;
    private int likeCount;
    private Instant publishedAt;
}
