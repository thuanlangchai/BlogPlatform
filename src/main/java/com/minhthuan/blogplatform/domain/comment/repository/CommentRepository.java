package com.minhthuan.blogplatform.domain.comment.repository;

import com.minhthuan.blogplatform.domain.comment.dto.CommentCountResponse;
import com.minhthuan.blogplatform.domain.comment.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    int countByPostId(Long postId);
    @Query("""
            SELECT c.post.id, COUNT(c.id)
            FROM Comment c
            WHERE c.post.id IN :postIds
            GROUP BY c.post.id
        """)
    List<CommentCountResponse> countCommentsByPostIdIn(Set<Long> postIds);
}
