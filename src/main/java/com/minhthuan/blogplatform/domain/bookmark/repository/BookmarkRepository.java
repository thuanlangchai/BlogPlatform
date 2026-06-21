package com.minhthuan.blogplatform.domain.bookmark.repository;

import com.minhthuan.blogplatform.domain.bookmark.entity.Bookmark;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findByUser(User user);
}
