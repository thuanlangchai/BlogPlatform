package com.minhthuan.blogplatform.domain.post.repository;

import com.minhthuan.blogplatform.domain.post.dto.CategoryPostCount;
import com.minhthuan.blogplatform.domain.post.dto.UserPostCount;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.List;

import java.util.Optional;
import java.util.Set;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    @Query("""
                SELECT p.user.id, COUNT(p) 
                FROM Post p 
                WHERE p.user.id IN :userIds
                GROUP BY p.user.id
            """)
    List<UserPostCount> getAllCountPostByUserId(Set<Long> userIds);

    @Query("""
                SELECT p.category.id, COUNT(p) 
                FROM Post p 
                WHERE p.category.id IN :categoryIds
                GROUP BY p.category.id
            """)
    List<CategoryPostCount> getAllCountPostByCategoryId(Set<Long> categoryIds);

    @Query("""
                SELECT COUNT(p) 
                FROM Post p 
                WHERE p.user.id = :userId
            """)
    Long countByUserId(Long userId);

    Long countByCategoryId(Long categoryId);

    @Query("""
                SELECT p
                FROM Post p 
                WHERE p.status = 'PUBLISHED'
            """)
    Page<Post> findAllPostPublished(Pageable pageable);

    @Query("""
                SELECT p
                FROM Post p
                WHERE p.status = 'PUBLISHED'
                  AND p.createdAt >= :from
                ORDER BY (COALESCE(p.likeCount, 0) + COALESCE(p.viewCount, 0)) DESC,
                         p.createdAt DESC
            """)
    List<Post> getPostsTrending(Instant from, Pageable pageable);

    Optional<Post> findBySlug(String slug);
}
