package com.minhthuan.blogplatform.domain.post.controller;

import com.minhthuan.blogplatform.domain.post.service.PostService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
@Tag(name = "Post Controller", description = "Post api for post management")
public class PostController {
    private final PostService postService;

    @GetMapping
    public ResponseEntity<?> getPosts(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "2") int size, HttpServletRequest request) {
        return ResponseEntity.ok(postService.getAllPostSummary(page, size, request));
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
}
