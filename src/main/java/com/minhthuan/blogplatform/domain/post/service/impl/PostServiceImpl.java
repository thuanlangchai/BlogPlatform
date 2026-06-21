package com.minhthuan.blogplatform.domain.post.service.impl;

import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;

    @Override
    public int findPostsByUserId(Long userId) {
        return postRepository.countPostByUserId(userId);
    }

    @Override
    public int findPostsByCategoryId(Long categoryId) {
        return postRepository.countPostByCategoryId(categoryId);
    }
}
