package com.minhthuan.blogplatform.domain.post.service;

import org.springframework.stereotype.Service;


public interface PostService {
    int findPostsByUserId(Long userId);
    int findPostsByCategoryId(Long categoryId);
}
