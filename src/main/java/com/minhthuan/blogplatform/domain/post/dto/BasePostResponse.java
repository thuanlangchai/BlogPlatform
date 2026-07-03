package com.minhthuan.blogplatform.domain.post.dto;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public abstract class BasePostResponse {
    private PublicUserResponse author;
    private CategoryResponse category;
}
