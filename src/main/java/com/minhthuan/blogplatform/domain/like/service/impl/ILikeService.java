package com.minhthuan.blogplatform.domain.like.service.impl;

import com.minhthuan.blogplatform.domain.like.entity.Like;
import com.minhthuan.blogplatform.domain.like.repository.LikeRepository;
import com.minhthuan.blogplatform.domain.like.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ILikeService implements LikeService {
    private final LikeRepository likeRepository;

    @Override
    public void createLike(Like like) {

    }

    @Override
    public List<Like> find() {
        return likeRepository.findAll();
    }
}
