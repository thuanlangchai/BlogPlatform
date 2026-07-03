package com.minhthuan.blogplatform.domain.bookmark.repository;

import com.minhthuan.blogplatform.domain.bookmark.entity.Bookmark;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findByUser(User user);
    @Query("""
                    SELECT b.post 
                    FROM Bookmark b 
                    WHERE b.user = :user
            """)
    Page<Post> findPostsByUser(User user, Pageable pageable);
    boolean existsByUserAndPost(User user, Post post);
}
