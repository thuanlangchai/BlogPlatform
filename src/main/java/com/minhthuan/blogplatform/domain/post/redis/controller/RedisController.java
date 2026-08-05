package com.minhthuan.blogplatform.domain.post.redis.controller;

import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.redis.PostRedisService;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/redis")
@RequiredArgsConstructor
@Slf4j
public class RedisController {
    private final PostRedisService postRedisService;
    private final PostRepository postRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    @GetMapping
    public String clearRedis() {
        postRedisService.clear();
        return "Redis cache cleared";
    }
}
