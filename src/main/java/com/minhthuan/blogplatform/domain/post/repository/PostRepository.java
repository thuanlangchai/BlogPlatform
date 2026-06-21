package com.minhthuan.blogplatform.domain.post.repository;

import com.minhthuan.blogplatform.domain.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query("""
        SELECT COUNT(p) 
        FROM Post p 
        WHERE p.user.id = :userId
    """)
    int countPostByUserId(Long userId);

    @Query("""
        SELECT COUNT(p) 
        FROM Post p 
        WHERE p.category.id = :categoryId
    """)
    int countPostByCategoryId(Long categoryId);
}
