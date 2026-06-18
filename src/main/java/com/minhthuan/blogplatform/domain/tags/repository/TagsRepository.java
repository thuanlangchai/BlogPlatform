package com.minhthuan.blogplatform.domain.tags.repository;

import com.minhthuan.blogplatform.domain.tags.entity.Tags;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagsRepository extends JpaRepository<Tags,Long> {
}
