package com.minhthuan.blogplatform.domain.like.service;

import com.minhthuan.blogplatform.domain.like.entity.Like;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface LikeService {
    void createLike(Like like);
    List<Like> find();
}
