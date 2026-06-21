package com.minhthuan.blogplatform.domain.like.repository;

import com.minhthuan.blogplatform.domain.like.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
}
