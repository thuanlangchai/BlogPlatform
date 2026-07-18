package com.minhthuan.blogplatform.domain.post.redis;

import com.minhthuan.blogplatform.domain.post.dto.PostResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;

import java.util.List;

public interface PostRedisService {
    void clear();
    List<PostSummaryResponse> getAllPostSummary(int page, int size);
    void saveAllPostSummary(List<PostSummaryResponse> postSummaryResponses, int page, int size);
    Integer getPostBySlug(String slug);
    void savePostBySlug(String slug);
}
