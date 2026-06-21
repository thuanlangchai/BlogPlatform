package com.minhthuan.blogplatform.domain.post_tags.repository;

import com.minhthuan.blogplatform.domain.post_tags.entity.PostTags;
import com.minhthuan.blogplatform.domain.post_tags.key.PostTagsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostTagsRepository extends JpaRepository<PostTags, PostTagsId> {
}
