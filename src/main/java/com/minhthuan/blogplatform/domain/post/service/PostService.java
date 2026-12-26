package com.minhthuan.blogplatform.domain.post.service;

import com.minhthuan.blogplatform.domain.post.dto.PostResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;


public interface PostService {
    Map<Long, Long> countPostByUserId(Iterable<Post> postPage);
    Map<Long, Long> countPostByCategoryId(Iterable<Post> postPage);
    Page<PostSummaryResponse> getAllPostSummary(int page, int size, HttpServletRequest request);
    ApiResponse<List<PostSummaryResponse>> getPostsTrending();
    ApiResponse<PostResponse> getPostBySlug(String slug, HttpServletRequest request);
    Page<PostResponse> getMyPosts(int page, int size, HttpServletRequest request);
    void updatePost();
    void createPost();

}
