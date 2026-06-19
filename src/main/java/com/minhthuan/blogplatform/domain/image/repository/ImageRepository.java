package com.minhthuan.blogplatform.domain.image.repository;

import com.minhthuan.blogplatform.domain.image.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
