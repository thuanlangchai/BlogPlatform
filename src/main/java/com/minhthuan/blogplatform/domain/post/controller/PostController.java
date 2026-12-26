package com.minhthuan.blogplatform.domain.post.controller;

import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.redis.PostRedisService;
import com.minhthuan.blogplatform.domain.post.service.PostService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
@Tag(name = "Post Controller", description = "Post api for post management")
public class PostController {
    private final PostService postService;
    private final PostRedisService postRedisService;

    @GetMapping
    public ResponseEntity<?> getPosts(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "2") int size, HttpServletRequest request) {
        List<PostSummaryResponse> cachedPosts = postRedisService.getAllPostSummary(page, size);
        if (cachedPosts == null) {
            Page<PostSummaryResponse> postPage = postService.getAllPostSummary(page, size, request);
            cachedPosts = postPage.getContent();
            postRedisService.saveAllPostSummary(postPage.getContent(), page, size);
        }
        return ResponseEntity.ok(cachedPosts);
    }

    @GetMapping("/trending")
    public ResponseEntity<?> getPostsTrending() {
        return ResponseEntity.ok(postService.getPostsTrending());
    }

    @GetMapping("/{slug}")
    public ResponseEntity<?> getPostBySlug(@PathVariable String slug, HttpServletRequest request) {
        return ResponseEntity.ok(postService.getPostBySlug(slug, request));
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyPosts(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "2") int size, HttpServletRequest request) {
        return ResponseEntity.ok(postService.getMyPosts(page, size, request));
    }

    @PutMapping
    public ResponseEntity<?> updatePost() {
        postService.updatePost();
        return  ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping
    public ResponseEntity<?> savePost() {
        postService.createPost();
        return  ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
