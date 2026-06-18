package com.minhthuan.blogplatform.domain.category.repository;

import com.minhthuan.blogplatform.domain.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
