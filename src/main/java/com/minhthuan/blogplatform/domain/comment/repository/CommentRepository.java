package com.minhthuan.blogplatform.domain.comment.repository;

import com.minhthuan.blogplatform.domain.comment.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
