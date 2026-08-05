package com.minhthuan.blogplatform.domain.post.redis.impl;


import com.minhthuan.blogplatform.domain.post.dto.PostResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.redis.PostRedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class IPostRedisService implements PostRedisService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    public String getKey(int page, int size) {
        return "post_summary_page_" + page + "_size_" + size; // post_summary_page_0_size_10
    }

    @Override
    public void clear() {
        redisTemplate.getConnectionFactory().getConnection().flushAll();
    }

    @Override
    public List<PostSummaryResponse> getAllPostSummary(int page, int size) {
        String key = getKey(page, size);
        String value = (String) redisTemplate.opsForValue().get(key);
        return value != null ?
                objectMapper.readValue(value, new TypeReference<List<PostSummaryResponse>>() {})
                : null;
    }

    @Override
    public void saveAllPostSummary(List<PostSummaryResponse> postSummaryResponses, int page, int size) {
        String key = getKey(page, size);
        String value = objectMapper.writeValueAsString(postSummaryResponses);
        redisTemplate.opsForValue().set(key, value);
    }

    @Override
    public Integer getPostBySlug(String slug) {
        Integer value = (Integer)  redisTemplate.opsForValue().get(slug);
        return  value != null ?
                redisTemplate.opsForHash().increment(slug, "count", 1).intValue()
                : null;
    }

    @Override
    public void savePostBySlug(String slug) {
        redisTemplate.opsForValue().set(slug, 1);
    }


}
