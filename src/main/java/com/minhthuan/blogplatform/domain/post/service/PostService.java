package com.minhthuan.blogplatform.domain.post.service;

import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.Map;


public interface PostService {
    Map<Long, Long> countPostByUserId(Page<Post> postPage);
    Map<Long, Long> countPostByCategoryId(Page<Post> postPage);
    Page<PostSummaryResponse> getAllPostSummary(int page, int size, HttpServletRequest request);
}
